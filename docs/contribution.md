# Contribution Guidelines

## Java Code Style

Follow the conventions below when contributing Java code. These guidelines are based on the Search interface adapter classes and are intended to complement Checkstyle.

### 1. Naming conventions

- Use `PascalCase` for class and interface names, such as `SearchController` and `SearchViewModelListener`.
- Name Java source files after their public class or interface.
- Use `camelCase` for methods, fields, parameters, and local variables, such as `prepareSuccessView` and `searchState`.
- Use `UPPER_SNAKE_CASE` for constants, such as `VIEW_NAME`.
- Use lowercase package names and preserve the existing package structure, such as `interface_adapter.search`.
- Choose descriptive names that reflect the purpose of each variable or method.

### 2. Indentation and formatting

- Use four spaces per indentation level; do not use tabs.
- Place opening braces on the same line as class, interface, method, and control-flow declarations.
- Place closing braces on their own line, aligned with the corresponding declaration or control statement.
- Always use braces for control-flow blocks.
- Separate methods with one blank line and use blank lines to separate logical groups of statements.
- Align wrapped method parameters with the first parameter.
- Use a consistent continuation indentation for wrapped expressions.
- End each source file with a newline and avoid trailing whitespace.

```java
public SearchPresenter(ViewManagerModel viewManagerModel,
                       SearchViewModel searchViewModel) {
    this.viewManagerModel = viewManagerModel;
    this.searchViewModel = searchViewModel;
}
```

### 3. Whitespace

- Use one space around assignment and binary operators.
- Use one space after commas, but not before them.
- Use a space between a control-flow keyword and its opening parenthesis.
- Do not insert spaces between a method name and its opening parenthesis, or immediately inside parentheses or generic type brackets.

```java
for (SearchViewModelListener listener : listeners) {
    listener.stateChanged();
}
```

### 4. Package declarations and imports

- Place the package declaration first, followed by a blank line and imports.
- Use explicit imports rather than wildcard imports.
- Group project imports separately from Java standard-library imports, following the existing project-first convention.
- Sort imports alphabetically within each group.
- Remove unused and duplicate imports.

```java
import interface_adapter.ViewManagerModel;
import use_case.search.SearchOutputBoundary;
import use_case.search.SearchOutputData;
```

### 5. Fields, constants, and variables

- Keep instance fields `private` unless wider visibility is necessary.
- Declare dependencies and references that are not reassigned as `final`.
- Prefer `final` for local variables that are assigned only once.
- Declare shared constants using `static final` and appropriate visibility.
- Use `this` to distinguish fields from parameters with the same name.
- Declare collections using interface types such as `List` and instantiate them with concrete implementations such as `ArrayList`.
- Use parameterized generic types instead of raw collections, and use the diamond operator when the type can be inferred.

```java
private final List<SearchViewModelListener> listeners = new ArrayList<>();
public static final String VIEW_NAME = "Search";
```

### 6. Methods and class organization

- Declare fields before constructors and methods.
- Use verb-based method names, such as `getState`, `setState`, and `notifyStateChanged`.
- Follow JavaBean-style naming for getters and setters.
- Use `@Override` when implementing interface methods or overriding superclass methods.
- Use enhanced `for` loops when iterating over collections without needing an index.
- Keep one public top-level type per source file.

### 7. Javadoc and comments

- Use Javadoc (`/** ... */`) to describe the responsibility of public classes and interfaces.
- Document public methods and constructors when their purpose or contract is not obvious.
- Start Javadoc descriptions with a concise summary sentence ending in a period.
- Use `@param`, `@return`, and `@throws` where applicable when documenting a method.
- Keep comments accurate and avoid comments that merely repeat the code.

```java
/**
 * Executes the Search Use Case.
 *
 * @param query the query typed in
 */
public void execute(String query) {
    final SearchInputData searchInputData = new SearchInputData(query);
    userSearchUseCaseInteractor.execute(searchInputData);
}
```

## Checkstyle checklist

Before submitting a pull request, verify the following:

- [ ] Naming conventions are consistent.
- [ ] Indentation, braces, whitespace, and blank lines are correct.
- [ ] Imports are explicit, organized, and used.
- [ ] Fields have appropriate visibility and `final` modifiers.
- [ ] Javadoc is present where needed and accurately describes the code.
- [ ] The project's configured Checkstyle checks pass.

For a Maven project with the Checkstyle plugin configured, run:

```bash
mvn checkstyle:check
```

Use the project's required Maven profile if applicable.

## Relationship to Checkstyle

These guidelines correspond to common Checkstyle checks such as `TypeName`, `MethodName`, `MemberName`, `ConstantName`, `LocalVariableName`, `Indentation`, `FileTabCharacter`, `LeftCurly`, `RightCurly`, `NeedBraces`, `WhitespaceAround`, `WhitespaceAfter`, `AvoidStarImport`, `UnusedImports`, `RedundantImport`, `VisibilityModifier`, `FinalLocalVariable`, `MissingOverride`, and Javadoc checks. Some conventions are manual review guidelines rather than automatically enforceable rules.

These conventions were inferred from `SearchController.java`, `SearchPresenter.java`, `SearchState.java`, `SearchViewModel.java`, and `SearchViewModelListener.java`. Unused-import removal, more consistent Javadoc, and descriptive naming are recommended improvements rather than conventions followed perfectly by every sample. No Checkstyle XML configuration was supplied, so this document does not prescribe an unverified line-length limit, method-length limit, or exact set of enabled checks. The repository's actual Checkstyle configuration takes precedence.
