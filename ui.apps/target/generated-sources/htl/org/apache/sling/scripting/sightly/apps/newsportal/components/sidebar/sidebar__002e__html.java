/*******************************************************************************
 * Licensed to the Apache Software Foundation (ASF) under one
 * or more contributor license agreements.  See the NOTICE file
 * distributed with this work for additional information
 * regarding copyright ownership.  The ASF licenses this file
 * to you under the Apache License, Version 2.0 (the
 * "License"); you may not use this file except in compliance
 * with the License.  You may obtain a copy of the License at
 *
 *   http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing,
 * software distributed under the License is distributed on an
 * "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 * KIND, either express or implied.  See the License for the
 * specific language governing permissions and limitations
 * under the License.
 ******************************************************************************/
package org.apache.sling.scripting.sightly.apps.newsportal.components.sidebar;

import java.io.PrintWriter;
import java.util.Collection;
import javax.script.Bindings;

import org.apache.sling.scripting.sightly.render.RenderUnit;
import org.apache.sling.scripting.sightly.render.RenderContext;

public final class sidebar__002e__html extends RenderUnit {

    @Override
    protected final void render(PrintWriter out,
                                Bindings bindings,
                                Bindings arguments,
                                RenderContext renderContext) {
// Main Template Body -----------------------------------------------------------------------------

Object _global_model = null;
Collection var_collectionvar16_list_coerced$ = null;
Collection var_collectionvar36_list_coerced$ = null;
Collection var_collectionvar56_list_coerced$ = null;
Object _dynamic_properties = bindings.get("properties");
out.write("\n");
_global_model = renderContext.call("use", com.karthik.newsportal.core.models.HeaderTab.class.getName(), obj());
out.write("<div>\n\n");
{
    Object var_testvariable0 = renderContext.getObjectModel().resolveProperty(_global_model, "enableSwitch");
    if (renderContext.getObjectModel().toBoolean(var_testvariable0)) {
        out.write("<div class=\"sidebar-component\">\n<!-- Header -->\n\n<div class=\"sidebar-header\">\n");
        {
            Object var_testvariable1 = renderContext.getObjectModel().resolveProperty(_global_model, "logoLink");
            if (renderContext.getObjectModel().toBoolean(var_testvariable1)) {
                out.write("<img");
                {
                    Object var_attrvalue2 = renderContext.getObjectModel().resolveProperty(_global_model, "logoLink");
                    {
                        Object var_attrcontent3 = renderContext.call("xss", var_attrvalue2, "uri");
                        {
                            boolean var_shoulddisplayattr5 = (((null != var_attrcontent3) && (!"".equals(var_attrcontent3))) && ((!"".equals(var_attrvalue2)) && (!((Object)false).equals(var_attrvalue2))));
                            if (var_shoulddisplayattr5) {
                                out.write(" src");
                                {
                                    boolean var_istrueattr4 = (var_attrvalue2.equals(true));
                                    if (!var_istrueattr4) {
                                        out.write("=\"");
                                        out.write(renderContext.getObjectModel().toString(var_attrcontent3));
                                        out.write("\"");
                                    }
                                }
                            }
                        }
                    }
                }
                out.write(" alt=\"Logo\" width=\"200\" height=\"200\"/>");
            }
        }
        out.write("\n");
        {
            Object var_testvariable6 = renderContext.getObjectModel().resolveProperty(_global_model, "logoPath");
            if (renderContext.getObjectModel().toBoolean(var_testvariable6)) {
                out.write("<img");
                {
                    Object var_attrvalue7 = renderContext.getObjectModel().resolveProperty(_global_model, "logoPath");
                    {
                        Object var_attrcontent8 = renderContext.call("xss", var_attrvalue7, "uri");
                        {
                            boolean var_shoulddisplayattr10 = (((null != var_attrcontent8) && (!"".equals(var_attrcontent8))) && ((!"".equals(var_attrvalue7)) && (!((Object)false).equals(var_attrvalue7))));
                            if (var_shoulddisplayattr10) {
                                out.write(" src");
                                {
                                    boolean var_istrueattr9 = (var_attrvalue7.equals(true));
                                    if (!var_istrueattr9) {
                                        out.write("=\"");
                                        out.write(renderContext.getObjectModel().toString(var_attrcontent8));
                                        out.write("\"");
                                    }
                                }
                            }
                        }
                    }
                }
                out.write(" alt=\"Logo\" width=\"200\" height=\"200\"/>");
            }
        }
        out.write("\n");
        {
            Object var_testvariable11 = renderContext.getObjectModel().resolveProperty(_global_model, "logoMobileImage");
            if (renderContext.getObjectModel().toBoolean(var_testvariable11)) {
                out.write("<img");
                {
                    Object var_attrvalue12 = renderContext.getObjectModel().resolveProperty(_global_model, "logoMobileImage");
                    {
                        Object var_attrcontent13 = renderContext.call("xss", var_attrvalue12, "uri");
                        {
                            boolean var_shoulddisplayattr15 = (((null != var_attrcontent13) && (!"".equals(var_attrcontent13))) && ((!"".equals(var_attrvalue12)) && (!((Object)false).equals(var_attrvalue12))));
                            if (var_shoulddisplayattr15) {
                                out.write(" src");
                                {
                                    boolean var_istrueattr14 = (var_attrvalue12.equals(true));
                                    if (!var_istrueattr14) {
                                        out.write("=\"");
                                        out.write(renderContext.getObjectModel().toString(var_attrcontent13));
                                        out.write("\"");
                                    }
                                }
                            }
                        }
                    }
                }
                out.write(" alt=\"Mobile Logo\" width=\"200\" height=\"200\" class=\"sidebar-logo-mobile\"/>");
            }
        }
        out.write("\n</div>\n\n<!-- Header Links -->\n");
        {
            Object var_collectionvar16 = renderContext.getObjectModel().resolveProperty(_global_model, "headerLinks");
            {
                long var_size17 = ((var_collectionvar16_list_coerced$ == null ? (var_collectionvar16_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar16)) : var_collectionvar16_list_coerced$).size());
                {
                    boolean var_notempty18 = (var_size17 > 0);
                    if (var_notempty18) {
                        {
                            long var_end21 = var_size17;
                            {
                                boolean var_validstartstepend22 = (((0 < var_size17) && true) && (var_end21 > 0));
                                if (var_validstartstepend22) {
                                    out.write("<ul class=\"sidebar-header-links\">");
                                    if (var_collectionvar16_list_coerced$ == null) {
                                        var_collectionvar16_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar16);
                                    }
                                    long var_index23 = 0;
                                    for (Object link : var_collectionvar16_list_coerced$) {
                                        {
                                            boolean var_traversal25 = (((var_index23 >= 0) && (var_index23 <= var_end21)) && true);
                                            if (var_traversal25) {
                                                out.write("\n<br/>");
                                                {
                                                    Object var_26 = renderContext.call("xss", renderContext.getObjectModel().resolveProperty(link, "name"), "text");
                                                    out.write(renderContext.getObjectModel().toString(var_26));
                                                }
                                                out.write("</br>\n");
                                                {
                                                    Object var_testvariable27 = renderContext.getObjectModel().resolveProperty(link, "image");
                                                    if (renderContext.getObjectModel().toBoolean(var_testvariable27)) {
                                                        out.write("<img");
                                                        {
                                                            Object var_attrvalue28 = renderContext.getObjectModel().resolveProperty(link, "image");
                                                            {
                                                                Object var_attrcontent29 = renderContext.call("xss", var_attrvalue28, "uri");
                                                                {
                                                                    boolean var_shoulddisplayattr31 = (((null != var_attrcontent29) && (!"".equals(var_attrcontent29))) && ((!"".equals(var_attrvalue28)) && (!((Object)false).equals(var_attrvalue28))));
                                                                    if (var_shoulddisplayattr31) {
                                                                        out.write(" src");
                                                                        {
                                                                            boolean var_istrueattr30 = (var_attrvalue28.equals(true));
                                                                            if (!var_istrueattr30) {
                                                                                out.write("=\"");
                                                                                out.write(renderContext.getObjectModel().toString(var_attrcontent29));
                                                                                out.write("\"");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        {
                                                            Object var_attrvalue32 = renderContext.getObjectModel().resolveProperty(link, "name");
                                                            {
                                                                Object var_attrcontent33 = renderContext.call("xss", var_attrvalue32, "attribute");
                                                                {
                                                                    boolean var_shoulddisplayattr35 = (((null != var_attrcontent33) && (!"".equals(var_attrcontent33))) && ((!"".equals(var_attrvalue32)) && (!((Object)false).equals(var_attrvalue32))));
                                                                    if (var_shoulddisplayattr35) {
                                                                        out.write(" alt");
                                                                        {
                                                                            boolean var_istrueattr34 = (var_attrvalue32.equals(true));
                                                                            if (!var_istrueattr34) {
                                                                                out.write("=\"");
                                                                                out.write(renderContext.getObjectModel().toString(var_attrcontent33));
                                                                                out.write("\"");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        out.write(" width=\"200\" height=\"200\"/>");
                                                    }
                                                }
                                                out.write("\n");
                                            }
                                        }
                                        var_index23++;
                                    }
                                    out.write("</ul>");
                                }
                            }
                        }
                    }
                }
            }
            var_collectionvar16_list_coerced$ = null;
        }
        out.write("\n\n<!-- Navigation -->\n");
        {
            Object var_collectionvar36 = renderContext.getObjectModel().resolveProperty(_global_model, "sidebarNavigation");
            {
                long var_size37 = ((var_collectionvar36_list_coerced$ == null ? (var_collectionvar36_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar36)) : var_collectionvar36_list_coerced$).size());
                {
                    boolean var_notempty38 = (var_size37 > 0);
                    if (var_notempty38) {
                        {
                            long var_end41 = var_size37;
                            {
                                boolean var_validstartstepend42 = (((0 < var_size37) && true) && (var_end41 > 0));
                                if (var_validstartstepend42) {
                                    out.write("<ul class=\"sidebar-nav\">");
                                    if (var_collectionvar36_list_coerced$ == null) {
                                        var_collectionvar36_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar36);
                                    }
                                    long var_index43 = 0;
                                    for (Object nav : var_collectionvar36_list_coerced$) {
                                        {
                                            boolean var_traversal45 = (((var_index43 >= 0) && (var_index43 <= var_end41)) && true);
                                            if (var_traversal45) {
                                                out.write("\n<li>\n");
                                                {
                                                    Object var_testvariable46 = renderContext.getObjectModel().resolveProperty(nav, "desktopIcon");
                                                    if (renderContext.getObjectModel().toBoolean(var_testvariable46)) {
                                                        out.write("<img");
                                                        {
                                                            Object var_attrvalue47 = renderContext.getObjectModel().resolveProperty(nav, "desktopIcon");
                                                            {
                                                                Object var_attrcontent48 = renderContext.call("xss", var_attrvalue47, "uri");
                                                                {
                                                                    boolean var_shoulddisplayattr50 = (((null != var_attrcontent48) && (!"".equals(var_attrcontent48))) && ((!"".equals(var_attrvalue47)) && (!((Object)false).equals(var_attrvalue47))));
                                                                    if (var_shoulddisplayattr50) {
                                                                        out.write(" src");
                                                                        {
                                                                            boolean var_istrueattr49 = (var_attrvalue47.equals(true));
                                                                            if (!var_istrueattr49) {
                                                                                out.write("=\"");
                                                                                out.write(renderContext.getObjectModel().toString(var_attrcontent48));
                                                                                out.write("\"");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        out.write(" alt=\"\" class=\"nav-icon-desktop\" width=\"200\" height=\"200\"/>");
                                                    }
                                                }
                                                out.write("\n");
                                                {
                                                    Object var_testvariable51 = renderContext.getObjectModel().resolveProperty(nav, "mobileIcon");
                                                    if (renderContext.getObjectModel().toBoolean(var_testvariable51)) {
                                                        out.write("<img");
                                                        {
                                                            Object var_attrvalue52 = renderContext.getObjectModel().resolveProperty(nav, "mobileIcon");
                                                            {
                                                                Object var_attrcontent53 = renderContext.call("xss", var_attrvalue52, "uri");
                                                                {
                                                                    boolean var_shoulddisplayattr55 = (((null != var_attrcontent53) && (!"".equals(var_attrcontent53))) && ((!"".equals(var_attrvalue52)) && (!((Object)false).equals(var_attrvalue52))));
                                                                    if (var_shoulddisplayattr55) {
                                                                        out.write(" src");
                                                                        {
                                                                            boolean var_istrueattr54 = (var_attrvalue52.equals(true));
                                                                            if (!var_istrueattr54) {
                                                                                out.write("=\"");
                                                                                out.write(renderContext.getObjectModel().toString(var_attrcontent53));
                                                                                out.write("\"");
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        out.write(" alt=\"\" class=\"nav-icon-mobile\" width=\"200\" height=\"200\"/>");
                                                    }
                                                }
                                                out.write("\n\n");
                                                {
                                                    Object var_collectionvar56 = renderContext.getObjectModel().resolveProperty(nav, "links");
                                                    {
                                                        long var_size57 = ((var_collectionvar56_list_coerced$ == null ? (var_collectionvar56_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar56)) : var_collectionvar56_list_coerced$).size());
                                                        {
                                                            boolean var_notempty58 = (var_size57 > 0);
                                                            if (var_notempty58) {
                                                                {
                                                                    long var_end61 = var_size57;
                                                                    {
                                                                        boolean var_validstartstepend62 = (((0 < var_size57) && true) && (var_end61 > 0));
                                                                        if (var_validstartstepend62) {
                                                                            out.write("<ul>");
                                                                            if (var_collectionvar56_list_coerced$ == null) {
                                                                                var_collectionvar56_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar56);
                                                                            }
                                                                            long var_index63 = 0;
                                                                            for (Object t1 : var_collectionvar56_list_coerced$) {
                                                                                {
                                                                                    boolean var_traversal65 = (((var_index63 >= 0) && (var_index63 <= var_end61)) && true);
                                                                                    if (var_traversal65) {
                                                                                        out.write("\n<a");
                                                                                        {
                                                                                            String var_attrcontent66 = (renderContext.getObjectModel().toString(renderContext.call("xss", renderContext.getObjectModel().resolveProperty(t1, "url"), "uri")) + "</a");
                                                                                            out.write(" href=\"");
                                                                                            out.write(renderContext.getObjectModel().toString(var_attrcontent66));
                                                                                            out.write("\"");
                                                                                        }
                                                                                        out.write(">\n");
                                                                                    }
                                                                                }
                                                                                var_index63++;
                                                                            }
                                                                            out.write("</ul>");
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    var_collectionvar56_list_coerced$ = null;
                                                }
                                                out.write("\n</li>\n");
                                            }
                                        }
                                        var_index43++;
                                    }
                                    out.write("</ul>");
                                }
                            }
                        }
                    }
                }
            }
            var_collectionvar36_list_coerced$ = null;
        }
        out.write("\n\n</div>");
    }
}
out.write("\n\n <!-- Region -->\n<p>");
{
    String var_67 = ("Region: " + renderContext.getObjectModel().toString(renderContext.call("xss", renderContext.getObjectModel().resolveProperty(_dynamic_properties, "country"), "text")));
    out.write(renderContext.getObjectModel().toString(var_67));
}
out.write("</p>");


// End Of Main Template Body ----------------------------------------------------------------------
    }



    {
//Sub-Templates Initialization --------------------------------------------------------------------



//End of Sub-Templates Initialization -------------------------------------------------------------
    }

}

