package data_access;

import entity.Book;
import entity.BookFactory;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONObject;
import use_case.search.SearchDataAccessInterface;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO for user data implemented using an API.
 */
public class ApiSearchDataAccessObject implements SearchDataAccessInterface {
    private final OkHttpClient client = new OkHttpClient();
    private final BookFactory bookFactory;

    /**
     * Constructs this DAO.
     * @param bookFactory the factory used to create books from search results
     */
    public ApiSearchDataAccessObject(BookFactory bookFactory) {
        this.bookFactory = bookFactory;
    }

    /**
     * Quick manual test: runs one search against the real API.
     * @param args unused
     */
    public static void main(String[] args) {
        ApiSearchDataAccessObject dao = new ApiSearchDataAccessObject(new BookFactory());
        dao.search("Harry Potter");
    }

    /**
     * Searches Open Library for books matching the query.
     * @param query the text to search for
     * @return up to 10 matching books, or null if the request failed
     */
    public List<Book> search(String query) {
        HttpUrl url = HttpUrl.get("https://openlibrary.org/search.json")
                .newBuilder()
                .addQueryParameter("fields", "key,title,author_name,first_publish_year,cover_i,isbn")
                .addQueryParameter("q", query)
                .build();

        Request request = new Request.Builder()
                .url(url)
                .build();

        List<Book> body = null;
        try (Response response = client.newCall(request).execute()) {
            if (response.isSuccessful()) {
                body = parseBooks(response.body().string());
            } else {
                System.out.println("Request failed with code " + response.code());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        return body;
    }

    private List<Book> parseBooks(String response) {
        JSONArray docs = new JSONObject(response).getJSONArray("docs");
        int resultCount = Math.min(10, docs.length());
        List<Book> books = new ArrayList<>();

        for (int i = 0; i < resultCount; i++) {
            JSONObject doc = docs.getJSONObject(i);

            // Extract the author
            JSONArray authors = doc.optJSONArray("author_name");
            String author = authors == null ? null : authors.optString(0, null);

            // Extract the isbn
            JSONArray isbns = doc.optJSONArray("isbn");
            String isbn = isbns == null ? null : isbns.optString(0, null);

            // Extract first publication year
            Integer publicationYear = doc.isNull("first_publish_year")
                    ? null : doc.getInt("first_publish_year");

            // Extract cover id
            Integer coverId = doc.isNull("cover_i")
                    ? null : doc.getInt("cover_i");

            books.add(bookFactory.create(
                    doc.getString("key"),
                    doc.getString("title"),
                    author,
                    publicationYear,
                    isbn,
                    coverId
            ));
        }

        return books;
    }
}
