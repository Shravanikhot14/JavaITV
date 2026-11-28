package oops.abstraction;

public class StarHealth extends HealthInsurance{

	@Override
	public void claim() {
		System.out.println("Claim: Star Health");
		
	}

	@Override
	public void policy() {
		System.out.println("Policy: Star Health");
		
	}

	@Override
	public void networkHospitals() {
		System.out.println("Network Hospitals: Star Health");
		
	}

}
