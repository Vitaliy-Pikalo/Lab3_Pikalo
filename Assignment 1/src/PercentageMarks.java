public class PercentageMarks {
    private float totalMarksSwen311, totalMarksSwen411, totalMarksSwen431, totalMarksCmpsc221;
    private float obtainedMarksSweng311, obtainedMarksSweng411, obtainedMarksSweng431, obtainedMarksCmpsc221;
    private float totalMArks, obtainedMarks, percentageMarks;

    public PercentageMarks(float totalSweng311, float obtainedSweng311,
                           float totalSweng411, float obtainedSweng411,
                           float totalSweng431, float obtainedSweng431,
                           float totalCmpsc221, float obtainedCmpsc221) {

        this.totalMarksSwen311 = fixRange(totalSweng311);
        this.totalMarksSwen411 = fixRange(totalSweng411);
        this.totalMarksSwen431 = fixRange(totalSweng431);
        this.totalMarksCmpsc221 = fixRange(totalCmpsc221);

        this.obtainedMarksSweng311 = fixObt(obtainedSweng311, this.totalMarksSwen311);
        this.obtainedMarksSweng411 = fixObt(obtainedSweng411, this.totalMarksSwen411);
        this.obtainedMarksSweng431 = fixObt(obtainedSweng431, this.totalMarksSwen431);
        this.obtainedMarksCmpsc221 = fixObt(obtainedCmpsc221, this.totalMarksCmpsc221);
    }

    // keep totals in 1–100
    private float fixRange(float x) {
        if (x < 1) return 1;
        if (x > 100) return 100;
        return x;
    }

    // make sure obtained ≤ total
    private float fixObt(float o, float t) {
        if (o < 0) return 0;
        if (o > t) return t;
        return o;
    }

    public void getValues() {
        System.out.println("Total marks of Sweng 311: " + this.totalMarksSwen311);
        System.out.println("Obtained marks of Sweng 311: " + this.obtainedMarksSweng311);
        System.out.println("Total marks of Sweng 411: " + this.totalMarksSwen411);
        System.out.println("Obtained marks of Sweng 411: " + this.obtainedMarksSweng411);
        System.out.println("Total marks of Sweng 431: " + this.totalMarksSwen431);
        System.out.println("Obtained marks of Sweng 431: " + this.obtainedMarksSweng431);
        System.out.println("Total marks of Cmpsc 221: " + this.totalMarksCmpsc221);
        System.out.println("Obtained marks of Cmpsc 221: " + this.obtainedMarksCmpsc221);
    }

    public void computePercentage() {
        this.totalMArks = this.totalMarksSwen311 + this.totalMarksSwen411 + this.totalMarksSwen431 + this.totalMarksCmpsc221;
        this.obtainedMarks = this.obtainedMarksSweng311 + this.obtainedMarksSweng411 + this.obtainedMarksSweng431 + this.obtainedMarksCmpsc221;
        this.percentageMarks = this.obtainedMarks / this.totalMArks * 100;
    }

    public void getPercentageMarks() {
        System.out.println("Total Marks: " + this.totalMArks);
        System.out.println("Total Obtained MArks: " + this.obtainedMarks);
        System.out.println("Percentage Marks: " + this.percentageMarks);
    }
}
