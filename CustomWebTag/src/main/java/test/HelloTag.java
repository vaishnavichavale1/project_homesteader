package test;
import java.io.StringWriter;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.tagext.SimpleTagSupport;

public class HelloTag extends SimpleTagSupport {
	
public void doTag() throws JspException{
	
	 private String  message;
	
	public void SetMessage(String message) {
		this.message=message;
	}
	JspWriter out=getJspContext().getOut();
	
	if(message!=null)
	{
		out.println(message);
	}else
	{
		StringWriter sw=new StringWriter();
		getJspBody().invoke(sw);
		out.println(sw.toString());
	}
	out.println("Custom Tag Executed Succesfully");
}
}
