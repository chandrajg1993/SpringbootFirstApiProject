<%@ include file ="common/header.jspf"%>
<%@ include file ="common/navigation.jspf"%>

<div class ="container">


        <h1>Add Todos Details</h1>


        <form:form method ="post"  modelAttribute="todo">
                <fieldSet class ="mb-3">
                    <form:label path = "description">Description</form:label>
                    <form:input type="text" path = "description"  required="required"/>
                    <form:errors type="text" path = "description" cssClass="text-warning"/>
                </fieldSet>

             <fieldSet class ="mb-3">
                    <form:label path = "targetDate">Target Date</form:label>
                    <form:input type="text" path = "targetDate"  required="required"/>
                    <form:errors type="text" path = "targetDate" cssClass="text-warning"/>
                </fieldSet>

                 <form:input type="hidden" path = "id" />
                  <form:input type="hidden" path = "done" />
                  <input type="Submit" class ="btn btn-success"/>

          </form:form>

         </div>

    <script type="text/javascript">
    	$('#targetDate').datepicker({
    	    format: 'yyyy-mm-dd'
    	});
<%@ include file ="common/footer.jspf"%>

        </div>
</html>
