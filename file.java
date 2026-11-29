<!DOCTYPE html>
<html lang="en">
<head>
<meta http-equiv="X-UA-Compatible" content="IE=edge">
<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1">
<meta charset="utf-8">
<title>Java Source Code Example</title>
<meta name="generator" content="Oracle DARB XHTML Converter (Mode = document) - Version 5.1.1 Build 026" />
<meta name="dcterms.created" content="2010-02-05T6:25:25Z" />
<meta name="robots" content="all" />
<meta name="dcterms.title" content="Secure Enterprise Search Administration API Guide" />
<meta name="dcterms.identifier" content="E14133-02" />
<meta name="dcterms.isVersionOf" content="BENAD" />
<link rel="Start" href="../../index.htm" title="Home" type="text/html" />
<link rel="Copyright" href="../../dcommon/html/cpyr.htm" title="Copyright" type="text/html" />

<script type="application/javascript"  src="../../dcommon/js/headfoot.js"></script>
<script type="application/javascript"  src="../../nav/js/doccd.js"></script>
<link rel="Contents" href="toc.htm" title="Contents" type="text/html" />
<link rel="Prev" href="java.htm" title="Previous" type="text/html" />
<link rel="Next" href="java002.htm" title="Next" type="text/html" />
<link rel="alternate" href="../e14133.pdf" title="PDF version" type="application/pdf" />
<link rel="alternate" href="../E14133-02.epub" title="ePub version" type="application/epub+zip" />
<link rel="alternate" href="../E14133-02.mobi" title="Mobipocket version" type="application/x-mobipocket-ebook" />
<link rel="schema.dcterms" href="http://purl.org/dc/terms/" />
<link rel="stylesheet" href="../../dcommon/css/fusiondoc.css">
<link rel="stylesheet" type="text/css"  href="../../dcommon/css/header.css">
<link rel="stylesheet" type="text/css"  href="../../dcommon/css/footer.css">
<link rel="stylesheet" type="text/css"  href="../../dcommon/css/fonts.css">
<link rel="stylesheet" href="../../dcommon/css/foundation.css">
<link rel="stylesheet" href="../../dcommon/css/codemirror.css">
<link rel="stylesheet" type="text/css" title="Default" href="../../nav/css/html5.css">
<link rel="stylesheet" href="../../dcommon/css/respond-480-tablet.css">
<link rel="stylesheet" href="../../dcommon/css/respond-768-laptop.css">
<link rel="stylesheet" href="../../dcommon/css/respond-1140-deskop.css">
<script type="application/javascript" src="../../dcommon/js/modernizr.js"></script>
<script type="application/javascript" src="../../dcommon/js/codemirror.js"></script>
<script type="application/javascript" src="../../dcommon/js/jquery.js"></script>
<script type="application/javascript" src="../../dcommon/js/foundation.min.js"></script>
<script type="application/javascript" src="../../dcommon/js/jqfns.js"></script>
<script type="application/javascript" src="../../dcommon/js/ohc-inline-videos.js"></script>
<!-- Add fancyBox -->
<link rel="stylesheet" href="../../dcommon/fancybox/jquery.fancybox.css?v=2.1.5" type="text/css" media="screen" />
<script type="text/javascript" src="../../dcommon/fancybox/jquery.fancybox.pack.js?v=2.1.5"></script>
<!-- Optionally add helpers - button, thumbnail and/or media -->
<link rel="stylesheet"  href="../../dcommon/fancybox/helpers/jquery.fancybox-buttons.css?v=1.0.5"  type="text/css" media="screen" />
<script type="text/javascript" src="../../dcommon/fancybox/helpers/jquery.fancybox-buttons.js?v=1.0.5"></script>
<script type="text/javascript" src="../../dcommon/fancybox/helpers/jquery.fancybox-media.js?v=1.0.6"></script>
<link rel="stylesheet"  href="../../dcommon/fancybox/helpers/jquery.fancybox-thumbs.css?v=1.0.7"  type="text/css" media="screen" />
<script type="text/javascript" src="../../dcommon/fancybox/helpers/jquery.fancybox-thumbs.js?v=1.0.7"></script>
<script>window.ohcglobal || document.write('<script src="/en/dcommon/js/global.js">\x3C/script>')</script></head>
<body>
<a href="#BEGIN" class="accessibility-top skipto" tabindex="0">Go to main content</a>
<header><!--
<div class="zz-skip-header"><a id="top" href="#BEGIN">Go to main content</a>--></header>
<div class="row" id="CONTENT">
<div class="IND large-9 medium-8 columns">
<a id="BEGIN" name="BEGIN"></a>
<span id="PAGE" style="display:none;">176/183</span> <!-- End Header --><a id="BGBFHDFH"></a><a id="BENAD385"></a>
<div class="sect1"><!-- infolevel="all" infotype="General" -->
<h1 class="sect1">Java <a id="sthref1497"></a><a id="sthref1498"></a>Source Code Example</h1>
<p>The following source code is an example named CreateWebSource.java. If you want, you can copy and paste this example into a file on your Oracle SES host.</p>
<p>This example uses a stateless Administration API client to do the following:</p>
<ol>
<li>
<p>Create a Web source named <code>web1</code>.</p>
</li>
<li>
<p>Export <code>web1</code> to show the full definition.</p>
</li>
<li>
<p>Create a source group named <code>Web</code> containing <code>web1</code>.</p>
</li>
<li>
<p>Create and start a schedule named <code>schedule1</code> for <code>web1</code>.</p>
</li>
<li>
<p>Print the status of <code>schedule1</code> after 30 seconds.</p>
</li>
</ol>
<p>CreateWebSource.java obtains values for these variables from the command-line arguments:</p>
<ul>
<li>
<p>webServiceURL</p>
</li>
<li>
<p>userName</p>
</li>
<li>
<p>password</p>
</li>
<li>
<p>webSourceURL</p>
</li>
</ul>
<p>For more information about these arguments, see <a href="java002.htm#BGBHEAAG">"Shell Script Example"</a>.</p>
<pre>
import oracle.search.admin.api.ws.client.AdminAPIRuntimeFault;
import oracle.search.admin.api.ws.client.AdminAPIRuntimeFault_Exception;
import oracle.search.admin.api.ws.client.AdminKeyPair;
import oracle.search.admin.api.ws.client.AdminPortType;
import oracle.search.admin.api.ws.client.AdminService;
import oracle.search.admin.api.ws.client.Credentials;
import oracle.search.admin.api.ws.client.ObjectKey;
import oracle.search.admin.api.ws.client.ObjectOutput;
 
import java.util.List;
import java.net.URL;
 
import javax.xml.ws.BindingProvider;
import javax.xml.namespace.QName;
 
public class CreateWebSource
{
  public static void main(String[] args) throws Exception
  {
    System.out.println( "" );
 
    try
    {
      if ( args == null || args.length != 4 )
      {
        System.out.println(
          "Usage:\n  CreateWebSource &lt;webServiceURL&gt; &lt;userName&gt; &lt;password&gt; &lt;webSourceURL&gt;"
        );
      }
      else
      {
        // Get web service URL from command-line arguments
        String webServiceURL = args[0];
        System.out.println( "Using web service URL \"" + webServiceURL + "\"\n" ); 
        
        // Get username and password
        String userName = args[1];
        String password = args[2];
  
        // Get stateless web service client
        AdminPortType adminPort = 
          getStatelessWebServiceClient( webServiceURL );
      
        // Create Credentials object for operations
        Credentials credentials = new Credentials();
        credentials.setUserName( userName );
        credentials.setPassword( password );
 
        // 1. Create a simple web source
        String webSourceURL = args[3];
        String webSourceXML = 
"&lt;?xml version=\"1.0\" encoding=\"UTF-8\"?&gt;" +
"&lt;search:config productVersion=\"11.1.2.0.0\" xmlns:search=\"http://xmlns.oracle.com/search\"&gt;" +
"  &lt;search:sources&gt;" +
"    &lt;search:webSource&gt;" +
"      &lt;search:name&gt;web1&lt;/search:name&gt;" +
"        &lt;search:startingUrls&gt;" +
"          &lt;search:startingUrl&gt;" +
"            &lt;search:url&gt;" + webSourceURL + "&lt;/search:url&gt;" +
"          &lt;/search:startingUrl&gt;" +
"        &lt;/search:startingUrls&gt;" +
"      &lt;/search:webSource&gt;" +
"  &lt;/search:sources&gt;" +
"&lt;/search:config&gt;";
 
        adminPort.createAll(
          "source",
          webSourceXML,
          "<span class="italic">password</span>",
          credentials,
          null,
          null,
          "en" 
        );
 
        // 2. Export all sources to show the full definition
        ObjectOutput oo = adminPort.exportAll(
          "source",
          null,
          "<span class="italic">password</span>",
          credentials,
          null,
          "en"
        );
        System.out.println("Web Source XML = \n" + oo.getObjectXML() );
 
        // 3. Create a source group for the source
        String sourceGroupXML = 
"&lt;?xml version=\"1.0\" encoding=\"UTF-8\"?&gt;" +
"&lt;search:config productVersion=\"11.1.2.0.0\" xmlns:search=\"http://xmlns.oracle.com/search\"&gt;" +
"  &lt;search:sourceGroups&gt;" +
"    &lt;search:sourceGroup&gt;" +
"      &lt;search:name&gt;Web&lt;/search:name&gt;" +
"      &lt;search:assignedSources&gt;" +
"        &lt;search:assignedSource&gt;web1&lt;/search:assignedSource&gt;" +
"      &lt;/search:assignedSources&gt;" +
"    &lt;/search:sourceGroup&gt;" +
"  &lt;/search:sourceGroups&gt;" +
"&lt;/search:config&gt;";
 
        adminPort.createAll(
          "sourceGroup",
          sourceGroupXML,
          null,
          credentials,
          null,
          null,
          "en"
        );
 
        System.out.println("Created source group...");
        
        // 4. Create a schedule for the web source
        String scheduleXML = 
"&lt;?xml version=\"1.0\" encoding=\"UTF-8\"?&gt;" +
"&lt;search:config productVersion=\"11.1.2.0.0\" xmlns:search=\"http://xmlns.oracle.com/search\"&gt;" +
"   &lt;search:schedules&gt;" +
"      &lt;search:schedule&gt;" +
"         &lt;search:name&gt;schedule1&lt;/search:name&gt;" +
"         &lt;search:crawlingMode&gt;ACCEPT_ALL&lt;/search:crawlingMode&gt;" +
"         &lt;search:recrawlPolicy&gt;PROCESS_CHANGED&lt;/search:recrawlPolicy&gt;" +
"         &lt;search:frequency&gt;" +
"            &lt;search:manual/&gt;" +
"         &lt;/search:frequency&gt;" +
"      &lt;search:assignedSources&gt;" +
"        &lt;search:assignedSource&gt;web1&lt;/search:assignedSource&gt;" +
"      &lt;/search:assignedSources&gt;" +
"      &lt;/search:schedule&gt;" +
"   &lt;/search:schedules&gt;" +
"&lt;/search:config&gt;";
 
        adminPort.createAll(
          "schedule",
          scheduleXML,
          null,
          credentials,
          null,
          null,
          "en"
        );
 
        System.out.println("Created schedule...");
        
        // 5. Start the schedule
        
        // Create object key for schedule name
        ObjectKey objectKey = new ObjectKey();
        AdminKeyPair keyPair = new AdminKeyPair();
        keyPair.setKeyName( "name" ); // schedules identified by name
        keyPair.setKeyValue( "schedule1" ); // schedule name
        objectKey.getAdminKeyPairs().add( keyPair );
        
        adminPort.start(
          "schedule",
          objectKey,
          null,
          null,
          credentials,
          null,
          null,
          "en"
        );
        
        System.out.println("Started schedule..."); 
        System.out.println("Waiting 30 seconds to get status...");
        Thread.sleep( 30000 );
 
        // 6. Use object key above to get schedule state
        oo = adminPort.getState(
          "schedule",
          objectKey,
          null, // request all state properties
          credentials,
          null,
          "en"
        );
        
        System.out.println("Schedule state XML = " + oo.getObjectXML() );
      }
    }
    catch (AdminAPIRuntimeFault_Exception e)
    {
      AdminAPIRuntimeFault runtimeFault = e.getFaultInfo();
      System.out.println("Caught AdminAPIRuntimeFault");
      System.out.println("  message      = " + runtimeFault.getMessage() );
      System.out.println("  errorCode    = " + runtimeFault.getErrorCode() );
      System.out.println("  causeMessage = " + runtimeFault.getCauseMessage() );
      System.out.println("  stackTrace   = " );
      e.printStackTrace( System.out );
      System.out.println("  causeStackTrace = \n" + runtimeFault.getCauseStackTrace() );
    }
    catch (Throwable t)
    {
      System.out.println("Caught unexpected run-time exception");
      System.out.println("  message    = " + t.getMessage() );
      System.out.println("  stackTrace = " );
      t.printStackTrace( System.out );
    }
  }
 
  /**
   * Initializes and returns a stateless admin web service client.
   */
  private static AdminPortType getStatelessWebServiceClient(
    String webServiceURL) throws Exception
  {
    AdminService adminService = new AdminService(
      new URL( webServiceURL ),
      new QName(
        "http://search.oracle.com/Admin",
        "AdminService"
      )
    );
 
    return adminService.getAdmin();
  }
}
</pre></div>
<!-- class="sect1" --></div>
<!-- class="ind" -->
<!-- Start Footer -->
</div>
<!-- add extra wrapper close div-->
<footer><!--
<hr />
<table class="cellalignment70">
<tr>
<td class="cellalignment77">
<table class="cellalignment75">
<tr>
<td class="cellalignment74"><a href="java.htm"><img width="24" height="24" src="../../dcommon/gifs/leftnav.gif" alt="Go to previous page" /><br />
<span class="icon">Previous</span></a></td>
<td class="cellalignment74"><a href="java002.htm"><img width="24" height="24" src="../../dcommon/gifs/rightnav.gif" alt="Go to next page" /><br />
<span class="icon">Next</span></a></td>
</tr>
</table>
</td>
<td class="cellalignment-copyrightlogo"><img width="144" height="18" src="../../dcommon/gifs/oracle.gif" alt="Oracle" /><br />
Copyright&nbsp;&copy;&nbsp;2009, 2010,&nbsp;Oracle&nbsp;and/or&nbsp;its&nbsp;affiliates.&nbsp;All&nbsp;rights&nbsp;reserved.<br />
<a href="../../dcommon/html/cpyr.htm">Legal Notices</a></td>
<td class="cellalignment79">
<table class="cellalignment73">
<tr>
<td class="cellalignment74"><a href="../../index.htm"><img width="24" height="24" src="../../dcommon/gifs/doclib.gif" alt="Go to Documentation Home" /><br />
<span class="icon">Home</span></a></td>
<td class="cellalignment74"><a href="../../nav/portal_booklist.htm"><img width="24" height="24" src="../../dcommon/gifs/booklist.gif" alt="Go to Book List" /><br />
<span class="icon">Book List</span></a></td>
<td class="cellalignment74"><a href="toc.htm"><img width="24" height="24" src="../../dcommon/gifs/toc.gif" alt="Go to Table of Contents" /><br />
<span class="icon">Contents</span></a></td>
<td class="cellalignment74"><a href="../../dcommon/html/feedback.htm"><img width="24" height="24" src="../../dcommon/gifs/feedbck2.gif" alt="Go to Feedback page" /><br />
<span class="icon">Contact Us</span></a></td>
</tr>
</table>
</td>
</tr>
</table>
--></footer>
<noscript>
<p>Scripting on this page enhances content navigation, but does not change the content in any way.</p>
</noscript>
</body>
</html>

