package club.model;

public class PremiumMembership extends Membership implements Freezable {
    private int frozenDays;

    public PremiumMembership(String name) {
        super(name);
    }

    public PremiumMembership(String name, int months) {
        super(name, months);
    }

    
    public String type() {
        return "PREMIUM";
    }

    
    protected double monthlyFee() {
        return 2500;
    }

   
    public double totalFee() {
        double total = super.totalFee();
        
        if(months>=6){
            return total-(total*0.1);
        }
        else{
            return total;
        }
    }

    
    public void freeze(int days) throws FreezeLimitException {
        if (frozenDays + days > MAX_FREEZE_DAYS) {
            throw new FreezeLimitException(
                    "Freeze limit exceeded: only " + (MAX_FREEZE_DAYS - frozenDays) + " day(s) left");
        }
        frozenDays += days;
    }

    
    public int getFrozenDays() {
        return frozenDays;
    }
}
