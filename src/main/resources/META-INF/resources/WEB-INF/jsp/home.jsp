<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
        <main class="container flex-grow-1 d-flex justify-content-center align-items-center">
        <div class="text-center">
            <h1 class="display-5 fw-bold">Welcome to Employment System</h1>
            <p class="text-muted mb-4">This is the home page.</p>
            <div class="border rounded-3 p-4 bg-light">
            <span class="text-secondary">Default view area will be displayed here.</span>
            </div>
        </div>
        </main>

        <footer class="bg-light py-3 mt-auto">
            <div class="container text-center">
                <small>José Luis Mendoza Tene | IBM Consulting | Application Developer Inter</small>
            </div>
        </footer>
    </body>
</html>