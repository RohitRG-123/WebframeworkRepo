package com.myfiles.ms.common.authorization;

import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;
import lombok.Builder;

/**
 * This class contains the authorization information which is passed along with
 * the input.
 * 
 * @author ROHAN
 */
@Getter
@Setter
@Builder
public class InterfaceAuthInfo implements Serializable {

	private static final long serialVersionUID = 1L;

	private String authBody;

	// Constructor
	public InterfaceAuthInfo(String authBody) {
		super();
		this.authBody = authBody;
	}
}
