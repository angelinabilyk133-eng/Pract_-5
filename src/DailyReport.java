class DailyReport extends ReportGenerator {
    @Override
    protected void collectData() {
        System.out.println("Збір даних за сьогодні...");
    }

    @Override
    protected void formatReport() {
        System.out.println("Форматування у PDF...");
    }
}