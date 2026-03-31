import java.util.List;

public class CompanyServiceImpl implements ICompanyService {

    @Override
    public Company getTopLevelParent(Company child) {
        if (child == null) return null;
        Company current = child;
        while (current.getParent() != null) {
            current = current.getParent();
        }
        return current;
    }

    @Override
    public long getEmployeeCountForCompanyAndChildren(Company company, List<Company> companies) {
        if (company == null || companies == null) return 0;
        long count = company.getEmployeeCount();
        for (Company c : companies) {
            if (c.getParent() == company) {
                count += getEmployeeCountForCompanyAndChildren(c, companies);
            }
        }
        return count;
    }
}