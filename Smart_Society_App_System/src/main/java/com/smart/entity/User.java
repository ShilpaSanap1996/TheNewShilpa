package com.smart.entity;

public class User {
	

	    private Long id;

	  
	    private Flat flat;

	 
	    private String name;

	    
	    private String email;

	
	    private String passwordHash;

	
	    private String phone;


	  //  private Role role ;

	    private String sname;
	    
	    private String fcmToken;

	    
	    private String profilePicUrl;

	  
	    private Boolean isActive ;

	   
	    private Boolean isOwner;

	    // ---- UserDetails implementation ----

//	    @Override
//	    public Collection<? extends GrantedAuthority> getAuthorities() {
//	        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
//	    }
//
//	    @Override
//	    public String getPassword() {
//	        return passwordHash;
//	    }
//
//	    @Override
//	    public String getUsername() {
//	        return email;
//	    }
//
//	    @Override
//	    public boolean isAccountNonExpired() {
//	        return true;
//	    }
//
//	    @Override
//	    public boolean isAccountNonLocked() {
//	        return isActive;
//	    }
//
//	    @Override
//	    public boolean isCredentialsNonExpired() {
//	        return true;
//	    }
//
//	    @Override
//	    public boolean isEnabled() {
//	        return isActive;
//	    }
	


}
