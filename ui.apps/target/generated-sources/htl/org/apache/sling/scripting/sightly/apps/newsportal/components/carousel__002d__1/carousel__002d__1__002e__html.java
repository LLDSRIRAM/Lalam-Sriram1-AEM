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
package org.apache.sling.scripting.sightly.apps.newsportal.components.carousel__002d__1;

import java.io.PrintWriter;
import java.util.Collection;
import javax.script.Bindings;

import org.apache.sling.scripting.sightly.render.RenderUnit;
import org.apache.sling.scripting.sightly.render.RenderContext;

public final class carousel__002d__1__002e__html extends RenderUnit {

    @Override
    protected final void render(PrintWriter out,
                                Bindings bindings,
                                Bindings arguments,
                                RenderContext renderContext) {
// Main Template Body -----------------------------------------------------------------------------

Object _global_model = null;
Collection var_collectionvar4_list_coerced$ = null;
Collection var_collectionvar15_list_coerced$ = null;
out.write("<div class=\"hii\">\n    ");
_global_model = renderContext.call("use", com.karthik.newsportal.core.models.CarouselModel.class.getName(), obj());
out.write("<div class=\"carousel-container\">\n\n        ");
{
    Object var_testvariable0 = renderContext.getObjectModel().resolveProperty(_global_model, "text");
    if (renderContext.getObjectModel().toBoolean(var_testvariable0)) {
        out.write("<h2>");
        {
            Object var_1 = renderContext.call("xss", renderContext.getObjectModel().resolveProperty(_global_model, "text"), "text");
            out.write(renderContext.getObjectModel().toString(var_1));
        }
        out.write("</h2>");
    }
}
out.write("\n        ");
{
    Object var_testvariable2 = renderContext.getObjectModel().resolveProperty(_global_model, "imagePath");
    if (renderContext.getObjectModel().toBoolean(var_testvariable2)) {
        out.write("<p>");
        {
            String var_3 = ("Path: " + renderContext.getObjectModel().toString(renderContext.call("xss", renderContext.getObjectModel().resolveProperty(_global_model, "imagePath"), "text")));
            out.write(renderContext.getObjectModel().toString(var_3));
        }
        out.write("</p>");
    }
}
out.write("\n\n        ");
{
    Object var_collectionvar4 = renderContext.getObjectModel().resolveProperty(_global_model, "slides");
    {
        long var_size5 = ((var_collectionvar4_list_coerced$ == null ? (var_collectionvar4_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar4)) : var_collectionvar4_list_coerced$).size());
        {
            boolean var_notempty6 = (var_size5 > 0);
            if (var_notempty6) {
                {
                    long var_end9 = var_size5;
                    {
                        boolean var_validstartstepend10 = (((0 < var_size5) && true) && (var_end9 > 0));
                        if (var_validstartstepend10) {
                            out.write("<div>");
                            if (var_collectionvar4_list_coerced$ == null) {
                                var_collectionvar4_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar4);
                            }
                            long var_index11 = 0;
                            for (Object slide : var_collectionvar4_list_coerced$) {
                                {
                                    boolean var_traversal13 = (((var_index11 >= 0) && (var_index11 <= var_end9)) && true);
                                    if (var_traversal13) {
                                        out.write("\n            <div class=\"slide-item\">\n                <h3>");
                                        {
                                            Object var_14 = renderContext.call("xss", renderContext.getObjectModel().resolveProperty(slide, "itemtext"), "text");
                                            out.write(renderContext.getObjectModel().toString(var_14));
                                        }
                                        out.write("</h3>\n                ");
                                        {
                                            Object var_collectionvar15 = renderContext.getObjectModel().resolveProperty(slide, "subitems");
                                            {
                                                long var_size16 = ((var_collectionvar15_list_coerced$ == null ? (var_collectionvar15_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar15)) : var_collectionvar15_list_coerced$).size());
                                                {
                                                    boolean var_notempty17 = (var_size16 > 0);
                                                    if (var_notempty17) {
                                                        {
                                                            long var_end20 = var_size16;
                                                            {
                                                                boolean var_validstartstepend21 = (((0 < var_size16) && true) && (var_end20 > 0));
                                                                if (var_validstartstepend21) {
                                                                    out.write("<ul>");
                                                                    if (var_collectionvar15_list_coerced$ == null) {
                                                                        var_collectionvar15_list_coerced$ = renderContext.getObjectModel().toCollection(var_collectionvar15);
                                                                    }
                                                                    long var_index22 = 0;
                                                                    for (Object sub : var_collectionvar15_list_coerced$) {
                                                                        {
                                                                            boolean var_traversal24 = (((var_index22 >= 0) && (var_index22 <= var_end20)) && true);
                                                                            if (var_traversal24) {
                                                                                out.write("\n                    <li>");
                                                                                {
                                                                                    Object var_25 = renderContext.call("xss", renderContext.getObjectModel().resolveProperty(sub, "subtext"), "text");
                                                                                    out.write(renderContext.getObjectModel().toString(var_25));
                                                                                }
                                                                                out.write("</li>\n                ");
                                                                            }
                                                                        }
                                                                        var_index22++;
                                                                    }
                                                                    out.write("</ul>");
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            var_collectionvar15_list_coerced$ = null;
                                        }
                                        out.write("\n            </div>\n        ");
                                    }
                                }
                                var_index11++;
                            }
                            out.write("</div>");
                        }
                    }
                }
            }
        }
    }
    var_collectionvar4_list_coerced$ = null;
}
out.write("\n\n    </div>\n</div>");


// End Of Main Template Body ----------------------------------------------------------------------
    }



    {
//Sub-Templates Initialization --------------------------------------------------------------------



//End of Sub-Templates Initialization -------------------------------------------------------------
    }

}

