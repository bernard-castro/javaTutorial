package string;

public class StringBufferTest {

	public static void main(String args[]) {
    	String s =  new StringBuilder("<script>\n")
    	.append("function recoverButton_").append("FormName()").append("HtmlName()").append("(){\n")
    	.append("document.getElementById(\"").append("HtmlName()").append("\").onclick=function(e){").append("OnclickText()").append("};\n")
    	.append("revertDynamicButtonOnClick('").append("FormName()").append("');")
    	.append("}\n")
    	.append("</script>\n")
    	.toString();
    	System.out.println(s);
	}
}
