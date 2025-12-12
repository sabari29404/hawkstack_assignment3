package hawkstack_dsa_project3;

public class string_has_balanced_parentheses {
	public static void main(String[] args) {
		/*		
				Problem: Check if a string has balanced parentheses.
				Example: '(()())' → true
				Edge case: Empty string → true
		*/			
				String a="(()())";
				
				System.out.println(chk(a));
			}
			
			public static boolean chk(String a) {
				
				int count=0;
				
				for(int i=0; i<a.length(); i++) {
					char ch=a.charAt(i);
					
					if(ch=='(') {
						count++;
					}
					if(ch==')') {
						count--;
					}
				}
				
				if(count==0) {
					return true;
				}
				return false;
	}
}
