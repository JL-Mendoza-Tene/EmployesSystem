<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="UTF-8">
        <link href="webjars/bootstrap/5.1.3/css/bootstrap.min.css" rel="stylesheet">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Home</title>
        <!-- Header fragment -->
      </head>
      <body class="d-flex flex-column min-vh-100">
        <%@ include file="common/header.jspf" %>
        
        <c:if test="${not empty unsuccess}">
            <div class="alert alert-danger">${unsuccess}</div>
        </c:if>
        <c:if test="${not empty success}">
            <div class="alert alert-success">${success}</div>
        </c:if>

        <main class="container flex-grow-1 d-flex justify-content-center align-items-center">
            <div class="container">
                <h1>Employees</h1>
                <div class="container">
                    <form:form id="searchForm" method="post" modelAttribute="searchEmployeeDTO">
                        <fieldset class="mb-3">				
                            <form:label path="firstName">First name</form:label>
                            <form:input type="text" path="firstName" />
                            <form:errors path="firstName" cssClass="text-danger"/>
                        </fieldset>
                        
                        <fieldset class="mb-3">				
                            <form:label path="lastName">Last name</form:label>
                            <form:input type="text" path="lastName" />
                            <form:errors path="lastName" cssClass="text-danger"/>
                        </fieldset>
                        <fieldset class="mb-3">				
                            <form:label path="position">Position</form:label>
                            <form:input type="text" path="position" placeholder=""/>
                            <form:errors path="position" cssClass="text-danger"/>
                        </fieldset>
                        <input value="Filter" type="submit" class="btn btn-success"/>
                        <input value="Clean filters" type="reset" class="btn btn-warning" id="clearBtn"/>
                    </form:form>
                </div>
                <div>
                    <table class="table">
                        <thead>
                        <tr>
                            <th>ID</th>
                            <th>First name</th>
                            <th>Middle name</th>
                            <th>Last name</th>
                            <th>Birth date</th>
                            <th>Position</th>
                            <th></th>
                            <th></th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach items="${employees}" var = "employee">
                            <tr>
                                <td>${employee.id}</td>
                                <td>${employee.firstName}</td>
                                <td>${employee.middleName}</td>
                                <td>${employee.lastName}</td>
                                <td>${employee.birthDate}</td>
                                <td>${employee.position}</td>
                                <td><a href="update-employee?id=${employee.id}" class="btn btn-success">Update </a></td>
                                <td><a href="add-compensation?id=${employee.id}" class="btn btn-update">Update </a></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                </div>
            </div>
        </main>

        <footer class="bg-light py-3 mt-auto">
            <div class="container text-center">
                <small>José Luis Mendoza Tene | IBM Consulting | Application Developer Inter</small>
            </div>
        </footer>
       
   
        <script>
            document.getElementById('searchForm').addEventListener('reset', function () {
                setTimeout(() => {
                    this.querySelectorAll('input[type="text"]').forEach(el => el.value = '');
                });
            });
        </script>


    </body>
</html>