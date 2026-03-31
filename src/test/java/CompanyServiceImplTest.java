import org.junit.jupiter.api.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CompanyServiceImplTest {

    private final Company main      = new Company(null, 2);
    private final Company book      = new Company(main, 3);
    private final Company manager   = new Company(main, 4);
    private final Company developer = new Company(manager, 8);
    private final Company design    = new Company(manager, 6);
    private final Company lawer     = new Company(null, 1);
    private final List<Company> list = List.of(main, book, manager, developer, design);
    private final ICompanyService companyService = new CompanyServiceImpl();

    //  getTopLevelParent - 5 тестів
    @Test
    void whenCompanyIsNullThenNull() {
        assertNull(companyService.getTopLevelParent(null));
    }

    @Test
    void whenCompanyHasNoParentItIsOnTop() {
        assertEquals(main, companyService.getTopLevelParent(main));
    }

    @Test
    void whenCompanyIsSingleItIsOnTop() {
        assertEquals(lawer, companyService.getTopLevelParent(lawer));
    }

    @Test
    void whenCompanyHasOneStepToTheTopThenFindTop() {
        assertEquals(main, companyService.getTopLevelParent(book));
    }

    @Test
    void whenCompanyHasTwoStepsToTheTopThenFindTop() {
        assertEquals(main, companyService.getTopLevelParent(developer));
    }

    //  getEmployeeCountForCompanyAndChildren - 10 тестів
    @Test
    void whenCompanyIsNullThenEmployeeCountIsZero() {
        assertEquals(0, companyService.getEmployeeCountForCompanyAndChildren(null, list));
    }

    @Test
    void whenCompaniesListIsNullThenOnlyOwnCount() {
        // null list = повертаємо 0 (захист від NPE)
        assertEquals(0, companyService.getEmployeeCountForCompanyAndChildren(main, null));
    }

    @Test
    void whenLeafCompanyThenOnlyOwnEmployees() {
        // book не має дочірніх у списку = лише власні 3
        assertEquals(3, companyService.getEmployeeCountForCompanyAndChildren(book, list));
    }

    @Test
    void whenLeafCompanyDesignThenOnlyOwnEmployees() {
        // design - leaf = лише 6
        assertEquals(6, companyService.getEmployeeCountForCompanyAndChildren(design, list));
    }

    @Test
    void whenLeafCompanyDeveloperThenOnlyOwnEmployees() {
        // developer - leaf = лише 8
        assertEquals(8, companyService.getEmployeeCountForCompanyAndChildren(developer, list));
    }

    @Test
    void whenManagerHasChildrenThenSumAll() {
        // manager(4) + developer(8) + design(6) = 18
        assertEquals(18, companyService.getEmployeeCountForCompanyAndChildren(manager, list));
    }

    @Test
    void whenRootCompanyThenSumAllDescendants() {
        // main(2) + book(3) + manager(4) + developer(8) + design(6) = 23
        assertEquals(23, companyService.getEmployeeCountForCompanyAndChildren(main, list));
    }

    @Test
    void whenCompanyNotInListThenOnlyOwnEmployees() {
        // lawer не в list, дочірніх немає → лише 1
        assertEquals(1, companyService.getEmployeeCountForCompanyAndChildren(lawer, list));
    }

    @Test
    void whenEmptyListThenOnlyOwnEmployees() {
        // порожній список - лише власні 2
        assertEquals(2, companyService.getEmployeeCountForCompanyAndChildren(main, List.of()));
    }

    @Test
    void whenSingleCompanyInListThenOnlyOwnEmployees() {
        // список тільки з самого main, без дочірніх
        assertEquals(2, companyService.getEmployeeCountForCompanyAndChildren(main, List.of(main)));
    }
}