package lj;

import am.e;
import android.os.Build;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v0.e0;

/* compiled from: ViewExt.kt */
/* loaded from: classes2.dex */
public final class s0 {
    public static final void a(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (Build.VERSION.SDK_INT >= 30) {
            view.performHapticFeedback(16);
            return;
        }
        Object systemService = view.getContext().getSystemService("vibrator");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        ((Vibrator) systemService).vibrate(100L);
    }

    @NotNull
    public static final r0 b(@NotNull TabLayout tabLayout, @NotNull Function1 block) {
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        r0 r0Var = new r0(block);
        ArrayList<TabLayout.c> arrayList = tabLayout.T;
        if (!arrayList.contains(r0Var)) {
            arrayList.add(r0Var);
        }
        return r0Var;
    }

    public static final ViewGroup.MarginLayoutParams c(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return (ViewGroup.MarginLayoutParams) layoutParams;
        }
        return null;
    }

    public static final boolean d(@NotNull List<e.d> list) {
        Object next;
        int i10;
        float f10;
        boolean z10;
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return true;
        }
        List<e.d> list2 = list;
        Iterator<T> it = list2.iterator();
        Object obj = null;
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                int i11 = ((e.d) next).f1248a;
                do {
                    Object next2 = it.next();
                    int i12 = ((e.d) next2).f1248a;
                    if (i11 > i12) {
                        next = next2;
                        i11 = i12;
                    }
                } while (it.hasNext());
            }
        }
        e.d dVar = (e.d) next;
        if (dVar != null) {
            i10 = dVar.f1248a;
        } else {
            i10 = 0;
        }
        Iterator<T> it2 = list2.iterator();
        if (it2.hasNext()) {
            obj = it2.next();
            if (it2.hasNext()) {
                int i13 = ((e.d) obj).f1248a;
                do {
                    Object next3 = it2.next();
                    int i14 = ((e.d) next3).f1248a;
                    if (i13 < i14) {
                        obj = next3;
                        i13 = i14;
                    }
                } while (it2.hasNext());
            }
        }
        e.d dVar2 = (e.d) obj;
        if (dVar2 != null) {
            f10 = dVar2.f1249b;
        } else {
            f10 = 0.0f;
        }
        if (i10 == 0) {
            if (f10 == Float.MAX_VALUE) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    public static final void e(@NotNull View view, String str) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        e0.i.v(view, str);
    }

    public static final void f(@NotNull View view, boolean z10) {
        int i10;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z10) {
            i10 = 0;
        } else if (!z10) {
            i10 = 8;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        view.setVisibility(i10);
    }

    public static final void g(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void h(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final void i(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }
}
