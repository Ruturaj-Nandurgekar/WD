<?xml version="1.0"?>

<xsl:stylesheet version="1.0"
xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

<xsl:template match="/">

<html>
<body>

<h2>Student Information</h2>

<table border="1">
<tr bgcolor="yellow">
    <th>ID</th>
    <th>Name</th>
    <th>Course</th>
    <th>City</th>
</tr>

<xsl:for-each select="students/student">
<tr>
    <td><xsl:value-of select="id"/></td>
    <td><xsl:value-of select="name"/></td>
    <td><xsl:value-of select="course"/></td>
    <td><xsl:value-of select="city"/></td>
</tr>
</xsl:for-each>

</table>

</body>
</html>

</xsl:template>
</xsl:stylesheet>