package club.app;

import club.model.BasicMembership;
import club.model.FreezeLimitException;
import club.model.Freezable;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
        Membership[] members = {
            new BasicMembership("Asha", 3),
            new BasicMembership("Ravi"),
            new PremiumMembership("Meera", 6),
            new PremiumMembership("Karan", 12)
        };

        for (Membership member : members) {
            System.out.println("Created: " + member.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        int[] freezeMemberIndexes = {2, 2, 3, 0};
        int[] freezeRequests = {20, 15, 30, 10};
        for (int i = 0; i < freezeRequests.length; i++) {
            Membership member = members[freezeMemberIndexes[i]];
            if (member instanceof Freezable) {
                Freezable freezable = (Freezable) member;
                try {
                    freezable.freeze(freezeRequests[i]);
                    System.out.println(member.getName() + ": frozen "
                            + freezable.getFrozenDays() + " day(s)");
                } catch (FreezeLimitException e) {
                    System.out.println(member.getName() + ": " + e.getMessage());
                }
            } else {
                System.out.println(member.getName()
                        + ": freezing not available for " + member.type());
            }
        }

        double total = 0;
        for (Membership member : members) {
            total += member.totalFee();
        }
        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.printf("Total fees: Rs. %.2f%n", total);
    }
}
