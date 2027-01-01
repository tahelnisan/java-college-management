package Project;

public class Professor extends Doctor {
    private static final long serialVersionUID = 1L;
    private String certifyingBody;

    public Professor(String name, int id, String degreeName, double salary, Department department, String certifyingBody) {
        super(name, id, degreeName, salary, department);
        setCertifyingBody(certifyingBody);
    }

    @Override
    public AcademicTitle getTitle() {
        return AcademicTitle.PROFESSOR;
    }

    @Override
    public String toString() {
        StringBuffer res = new StringBuffer();
        res.append(super.toString());
        res.append(" Certifying Body: ").append(certifyingBody);
        return res.toString();
    }

    public String getCertifyingBody() { return certifyingBody; }
    public void setCertifyingBody(String certifyingBody) { this.certifyingBody = certifyingBody; }
}