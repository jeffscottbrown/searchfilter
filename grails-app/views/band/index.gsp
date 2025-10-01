<!DOCTYPE html>
<html>
    <head>
        <meta name="layout" content="main" />
        <g:set var="entityName" value="${message(code: 'band.label', default: 'Band')}" />
        <title><g:message code="default.list.label" args="[entityName]" /></title>
    </head>
    <body>
    <div id="content" role="main">
        <div class="container">
            <section class="row">
                <a href="#list-band" class="skip" tabindex="-1"><g:message code="default.link.skip.label" default="Skip to content&hellip;"/></a>
                <div class="nav" role="navigation">
                    <ul>
                        <li><a class="home" href="${createLink(uri: '/')}"><g:message code="default.home.label"/></a></li>
                        <li><g:link class="create" action="create"><g:message code="default.new.label" args="[entityName]" /></g:link></li>
                    </ul>
                </div>
            </section>
            <section class="row">
                <div id="list-band" class="col-12 content scaffold-list" role="main">
                    <h1><g:message code="default.list.label" args="[entityName]" /></h1>
                    <g:if test="${flash.message}">
                        <div class="message" role="status">${flash.message}</div>
                    </g:if>
                    <g:form controller="band" action="index">
                        <table>
                            <thead>
                            <tr>
                                <th>Band Name</th>
                                <th>Country<br/>
                                    <band:countrySelect/>
                                </th>
                                <th>Genre<br/>
                                   <band:genreSelect/>
                                </th>
                            </tr>
                            </thead>
                            <tbody>
                                <g:each in="${bandList}" var="band" status="i">
                                    <tr class="${(i % 2) == 0 ? 'even' : 'odd'}">
                                        <td><f:display bean="${band}" property="name" /></td>
                                        <td><f:display bean="${band}" property="country" /></td>
                                        <td><f:display bean="${band}" property="genre" /></td>
                                    </tr>
                                </g:each>
                            </tbody>
                        </table>
                    </g:form>
                    <g:if test="${bandCount > params.int('max')}">
                    <div class="pagination">
                        <g:paginate total="${bandCount ?: 0}" />
                    </div>
                    </g:if>
                </div>
            </section>
        </div>
    </div>
    </body>
</html>