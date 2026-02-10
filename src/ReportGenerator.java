abstract class ReportGenerator {
    public final void generate() {
        collectData();
        formatReport();
        save();
    }
    protected abstract void collectData();
    protected abstract void formatReport();
    protected void save() {
        System.out.println("Звіт збережено у файл.");
    }
}

