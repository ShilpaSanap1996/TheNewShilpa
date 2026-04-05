package com.smart.entity;

public class Society {

	private Long id;

	private String name;

	private String address;

	private String city;

	private String state;

	private String pinCode;

	private Integer totalFlats;

	private String adminEmail;

	private String adminPhone;

	private String registrationNumber;

	private String logoUrl;

	private Boolean isActive;

//	    @OneToMany(mappedBy = "society", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//	    @Builder.Default
//	    private List<Flat> flats = new ArrayList<>();
//
//	    @OneToMany(mappedBy = "society", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
////	    @Builder.Default
//	    private List<Amenity> amenities = new ArrayList<>();
//
//	    @OneToMany(mappedBy = "society", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//	    @Builder.Default
//	    private List<Notice> notices = new ArrayList<>();

}
