package i;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.g1;
import com.uniqlo.sg.catalogue.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import v0.v0;

/* compiled from: AppCompatDelegateImpl.java */
/* loaded from: classes.dex */
public final class h implements v0.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f16662a;

    public h(g gVar) {
        this.f16662a = gVar;
    }

    @Override // v0.u
    public final v0 b(View view, v0 v0Var) {
        boolean z10;
        View view2;
        v0 v0Var2;
        int c10;
        int d5;
        boolean z11;
        int color;
        int e10 = v0Var.e();
        g gVar = this.f16662a;
        gVar.getClass();
        int e11 = v0Var.e();
        ActionBarContextView actionBarContextView = gVar.D;
        int i10 = 0;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) gVar.D.getLayoutParams();
            boolean z12 = true;
            if (gVar.D.isShown()) {
                if (gVar.f16615l0 == null) {
                    gVar.f16615l0 = new Rect();
                    gVar.f16616m0 = new Rect();
                }
                Rect rect = gVar.f16615l0;
                Rect rect2 = gVar.f16616m0;
                rect.set(v0Var.c(), v0Var.e(), v0Var.d(), v0Var.b());
                ViewGroup viewGroup = gVar.J;
                Method method = g1.f2575a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e12) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e12);
                    }
                }
                int i11 = rect.top;
                int i12 = rect.left;
                int i13 = rect.right;
                ViewGroup viewGroup2 = gVar.J;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                v0 a10 = e0.j.a(viewGroup2);
                if (a10 == null) {
                    c10 = 0;
                } else {
                    c10 = a10.c();
                }
                if (a10 == null) {
                    d5 = 0;
                } else {
                    d5 = a10.d();
                }
                if (marginLayoutParams.topMargin == i11 && marginLayoutParams.leftMargin == i12 && marginLayoutParams.rightMargin == i13) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i11;
                    marginLayoutParams.leftMargin = i12;
                    marginLayoutParams.rightMargin = i13;
                    z11 = true;
                }
                Context context = gVar.f16621s;
                if (i11 > 0 && gVar.L == null) {
                    View view3 = new View(context);
                    gVar.L = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = c10;
                    layoutParams.rightMargin = d5;
                    gVar.J.addView(gVar.L, -1, layoutParams);
                } else {
                    View view4 = gVar.L;
                    if (view4 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view4.getLayoutParams();
                        int i14 = marginLayoutParams2.height;
                        int i15 = marginLayoutParams.topMargin;
                        if (i14 != i15 || marginLayoutParams2.leftMargin != c10 || marginLayoutParams2.rightMargin != d5) {
                            marginLayoutParams2.height = i15;
                            marginLayoutParams2.leftMargin = c10;
                            marginLayoutParams2.rightMargin = d5;
                            gVar.L.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view5 = gVar.L;
                if (view5 != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && view5.getVisibility() != 0) {
                    View view6 = gVar.L;
                    if ((e0.d.g(view6) & 8192) == 0) {
                        z12 = false;
                    }
                    if (z12) {
                        color = j0.a.getColor(context, R.color.abc_decor_view_status_guard_light);
                    } else {
                        color = j0.a.getColor(context, R.color.abc_decor_view_status_guard);
                    }
                    view6.setBackgroundColor(color);
                }
                if (!gVar.Q && z10) {
                    e11 = 0;
                }
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z12 = false;
                z10 = false;
            }
            if (z12) {
                gVar.D.setLayoutParams(marginLayoutParams);
            }
        } else {
            z10 = false;
        }
        View view7 = gVar.L;
        if (view7 != null) {
            if (!z10) {
                i10 = 8;
            }
            view7.setVisibility(i10);
        }
        if (e10 != e11) {
            v0Var2 = v0Var.g(v0Var.c(), e11, v0Var.d(), v0Var.b());
            view2 = view;
        } else {
            view2 = view;
            v0Var2 = v0Var;
        }
        return e0.h(view2, v0Var2);
    }
}
