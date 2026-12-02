public class BacklogRule extends EligibilityRule {


    @Override 
    public String getRuleName() {
        return "backlogs";

    }

    @Override 
    public boolean check(Candidate candidate, Job job) {
        return candidate.getBacklogs() <= job.getMaximumBacklogs();
    }

    
}
