package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;
import kotlin.jvm.internal.Intrinsics;
import s1.c;

/* compiled from: FragmentLayoutInflaterFactory.java */
/* loaded from: classes.dex */
public final class c0 implements LayoutInflater.Factory2 {

    /* renamed from: a, reason: collision with root package name */
    public final h0 f3364a;

    public c0(h0 h0Var) {
        this.f3364a = h0Var;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        boolean z10;
        p0 f10;
        boolean equals = FragmentContainerView.class.getName().equals(str);
        h0 h0Var = this.f3364a;
        if (equals) {
            return new FragmentContainerView(context, attributeSet, h0Var);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, mp.t.f23572p0);
        if (attributeValue == null) {
            attributeValue = obtainStyledAttributes.getString(0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(1, -1);
        String string = obtainStyledAttributes.getString(2);
        obtainStyledAttributes.recycle();
        if (attributeValue != null) {
            try {
                z10 = Fragment.class.isAssignableFrom(z.b(context.getClassLoader(), attributeValue));
            } catch (ClassNotFoundException unused) {
                z10 = false;
            }
            if (z10) {
                int id2 = view != null ? view.getId() : 0;
                if (id2 == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                Fragment fragment = resourceId != -1 ? h0Var.y(resourceId) : null;
                if (fragment == null && string != null) {
                    fragment = h0Var.z(string);
                }
                if (fragment == null && id2 != -1) {
                    fragment = h0Var.y(id2);
                }
                if (fragment == null) {
                    z D = h0Var.D();
                    context.getClassLoader();
                    fragment = D.a(attributeValue);
                    fragment.f3308v = true;
                    fragment.E = resourceId != 0 ? resourceId : id2;
                    fragment.F = id2;
                    fragment.G = string;
                    fragment.f3309w = true;
                    fragment.A = h0Var;
                    a0<?> a0Var = h0Var.u;
                    fragment.B = a0Var;
                    Context context2 = a0Var.f3339b;
                    fragment.M = true;
                    if ((a0Var != null ? a0Var.f3338a : null) != null) {
                        fragment.M = true;
                    }
                    f10 = h0Var.a(fragment);
                    if (h0.H(2)) {
                        Log.v("FragmentManager", "Fragment " + fragment + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                } else if (!fragment.f3309w) {
                    fragment.f3309w = true;
                    fragment.A = h0Var;
                    a0<?> a0Var2 = h0Var.u;
                    fragment.B = a0Var2;
                    Context context3 = a0Var2.f3339b;
                    fragment.M = true;
                    if ((a0Var2 != null ? a0Var2.f3338a : null) != null) {
                        fragment.M = true;
                    }
                    f10 = h0Var.f(fragment);
                    if (h0.H(2)) {
                        Log.v("FragmentManager", "Retained Fragment " + fragment + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                    }
                } else {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
                }
                ViewGroup viewGroup = (ViewGroup) view;
                c.b bVar = s1.c.f30280a;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(fragment, viewGroup);
                s1.c.c(fragmentTagUsageViolation);
                c.b a10 = s1.c.a(fragment);
                if (a10.f30282a.contains(c.a.DETECT_FRAGMENT_TAG_USAGE) && s1.c.e(a10, fragment.getClass(), FragmentTagUsageViolation.class)) {
                    s1.c.b(a10, fragmentTagUsageViolation);
                }
                fragment.N = viewGroup;
                f10.k();
                f10.j();
                View view2 = fragment.O;
                if (view2 != null) {
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (fragment.O.getTag() == null) {
                        fragment.O.setTag(string);
                    }
                    fragment.O.addOnAttachStateChangeListener(new a(f10));
                    return fragment.O;
                }
                throw new IllegalStateException(a0.f.i("Fragment ", attributeValue, " did not create a view."));
            }
        }
        return null;
    }

    /* compiled from: FragmentLayoutInflaterFactory.java */
    /* loaded from: classes.dex */
    public class a implements View.OnAttachStateChangeListener {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p0 f3365a;

        public a(p0 p0Var) {
            this.f3365a = p0Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            p0 p0Var = this.f3365a;
            Fragment fragment = p0Var.f3532c;
            p0Var.k();
            c1.f((ViewGroup) fragment.O.getParent(), c0.this.f3364a.F()).e();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
