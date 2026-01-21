<%@ page import="org.openxava.application.MetaApplications" %>
<%@ page import="org.openxava.model.meta.MetaModule" %>
<%
    String app = request.getParameter("application");
    if (app == null) app = "campusqueue";

    java.util.Collection modules = MetaApplications.getMetaApplication(app).getMetaModules().values();
%>

<div id="modules_list">
  <div id="modules_list_core">
    <%
      for (Object o : modules) {
        MetaModule m = (MetaModule) o;
        String name = m.getName();
    %>
      <a href="<%=request.getContextPath()%>/m/<%=name%>?init=true" title="<%=m.getDescription()%>">
        <div class="module-row">
          <div class="module-name"><%=name%></div>
        </div>
      </a>
    <%
      }
    %>
  </div>
</div>
