package test.core.test;

public class TestOne {
	public static void main(String[] args) {
		/*String query = "Hi (#names#), how are you";
		List<String> namesList = new ArrayList<>();
		namesList.add("vikash");
		//namesList.add("subhash");
		namesList = namesList.stream().map(m -> "'"+m+"'").collect(Collectors.toList());
		System.out.println(String.join(",", namesList));*/
	/*	List<String> alist = new ArrayList<>();
		alist.add("vikash");
		alist.add("subhash");
		
		List<String> llist = new LinkedList<>();
		llist.add("vvikash");
		llist.add("ssubhash");
		
		alist = llist;
		System.out.println(alist);*/
		String query = "WITH ACL AS ( SELECT ACL_ID, ACL_PRIVILEGE FROM ADMIN_CPL_ACL_EXT_TGT EXT JOIN	ADMIN_USER_VENDOR UV ON UV.VENDOR_CODE = EXT.VENDOR_CODE @ AND UV.USER_ID IN (#USER_ID#) @ WHERE	EXT.ROLE_ID IS NULL OR EXT.ROLE_ID= '' OR EXT.ROLE_ID IN (SELECT ROLE_ID FROM ADMIN_MST_ROLE WHERE 1=1 @ and ROLE_NAME IN (#ROLE_NAMES#) @) ) SELECT	A.ACL_ID, A.ACL_SRC_PATH, A.ACL_SRC_NAME, ACL.ACL_PRIVILEGE FROM	ACL JOIN	ADMIN_CPL_ACL A	ON ACL.ACL_ID = A.ACL_ID";
		
		
System.out.println(null == null);		
		
	}
}
