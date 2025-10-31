package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: RecyclerViewAccessibilityDelegate.java */
/* loaded from: classes.dex */
public final class a0 extends v0.a {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f5659d;

    /* renamed from: e, reason: collision with root package name */
    public final a f5660e;

    /* compiled from: RecyclerViewAccessibilityDelegate.java */
    /* loaded from: classes.dex */
    public static class a extends v0.a {

        /* renamed from: d, reason: collision with root package name */
        public final a0 f5661d;

        /* renamed from: e, reason: collision with root package name */
        public final WeakHashMap f5662e = new WeakHashMap();

        public a(@NonNull a0 a0Var) {
            this.f5661d = a0Var;
        }

        @Override // v0.a
        public final boolean a(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            v0.a aVar = (v0.a) this.f5662e.get(view);
            if (aVar != null) {
                return aVar.a(view, accessibilityEvent);
            }
            return super.a(view, accessibilityEvent);
        }

        @Override // v0.a
        public final w0.g b(@NonNull View view) {
            v0.a aVar = (v0.a) this.f5662e.get(view);
            if (aVar != null) {
                return aVar.b(view);
            }
            return super.b(view);
        }

        @Override // v0.a
        public final void c(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            v0.a aVar = (v0.a) this.f5662e.get(view);
            if (aVar != null) {
                aVar.c(view, accessibilityEvent);
            } else {
                super.c(view, accessibilityEvent);
            }
        }

        @Override // v0.a
        public final void d(w0.f fVar, View view) {
            boolean z10;
            a0 a0Var = this.f5661d;
            RecyclerView recyclerView = a0Var.f5659d;
            if (recyclerView.C && !recyclerView.L && !recyclerView.f5472d.g()) {
                z10 = false;
            } else {
                z10 = true;
            }
            AccessibilityNodeInfo accessibilityNodeInfo = fVar.f33709a;
            View.AccessibilityDelegate accessibilityDelegate = this.f32828a;
            if (!z10) {
                RecyclerView recyclerView2 = a0Var.f5659d;
                if (recyclerView2.getLayoutManager() != null) {
                    recyclerView2.getLayoutManager().g0(fVar, view);
                    v0.a aVar = (v0.a) this.f5662e.get(view);
                    if (aVar != null) {
                        aVar.d(fVar, view);
                        return;
                    } else {
                        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                        return;
                    }
                }
            }
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }

        @Override // v0.a
        public final void e(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            v0.a aVar = (v0.a) this.f5662e.get(view);
            if (aVar != null) {
                aVar.e(view, accessibilityEvent);
            } else {
                super.e(view, accessibilityEvent);
            }
        }

        @Override // v0.a
        public final boolean f(@NonNull ViewGroup viewGroup, @NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            v0.a aVar = (v0.a) this.f5662e.get(viewGroup);
            if (aVar != null) {
                return aVar.f(viewGroup, view, accessibilityEvent);
            }
            return super.f(viewGroup, view, accessibilityEvent);
        }

        @Override // v0.a
        public final boolean g(View view, int i10, Bundle bundle) {
            boolean z10;
            a0 a0Var = this.f5661d;
            RecyclerView recyclerView = a0Var.f5659d;
            if (recyclerView.C && !recyclerView.L && !recyclerView.f5472d.g()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                RecyclerView recyclerView2 = a0Var.f5659d;
                if (recyclerView2.getLayoutManager() != null) {
                    v0.a aVar = (v0.a) this.f5662e.get(view);
                    if (aVar != null) {
                        if (aVar.g(view, i10, bundle)) {
                            return true;
                        }
                    } else if (super.g(view, i10, bundle)) {
                        return true;
                    }
                    RecyclerView.u uVar = recyclerView2.getLayoutManager().f5563b.f5468b;
                    return false;
                }
            }
            return super.g(view, i10, bundle);
        }

        @Override // v0.a
        public final void h(@NonNull View view, int i10) {
            v0.a aVar = (v0.a) this.f5662e.get(view);
            if (aVar != null) {
                aVar.h(view, i10);
            } else {
                super.h(view, i10);
            }
        }

        @Override // v0.a
        public final void i(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            v0.a aVar = (v0.a) this.f5662e.get(view);
            if (aVar != null) {
                aVar.i(view, accessibilityEvent);
            } else {
                super.i(view, accessibilityEvent);
            }
        }
    }

    public a0(@NonNull RecyclerView recyclerView) {
        this.f5659d = recyclerView;
        a aVar = this.f5660e;
        if (aVar != null) {
            this.f5660e = aVar;
        } else {
            this.f5660e = new a(this);
        }
    }

    @Override // v0.a
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        boolean z10;
        super.c(view, accessibilityEvent);
        if (view instanceof RecyclerView) {
            RecyclerView recyclerView = this.f5659d;
            if (recyclerView.C && !recyclerView.L && !recyclerView.f5472d.g()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                RecyclerView recyclerView2 = (RecyclerView) view;
                if (recyclerView2.getLayoutManager() != null) {
                    recyclerView2.getLayoutManager().d0(accessibilityEvent);
                }
            }
        }
    }

    @Override // v0.a
    public final void d(w0.f fVar, View view) {
        boolean z10;
        this.f32828a.onInitializeAccessibilityNodeInfo(view, fVar.f33709a);
        RecyclerView recyclerView = this.f5659d;
        if (recyclerView.C && !recyclerView.L && !recyclerView.f5472d.g()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 && recyclerView.getLayoutManager() != null) {
            RecyclerView.n layoutManager = recyclerView.getLayoutManager();
            RecyclerView recyclerView2 = layoutManager.f5563b;
            layoutManager.e0(recyclerView2.f5468b, recyclerView2.f5487p0, fVar);
        }
    }

    @Override // v0.a
    public final boolean g(View view, int i10, Bundle bundle) {
        boolean z10 = true;
        if (super.g(view, i10, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f5659d;
        if (recyclerView.C && !recyclerView.L && !recyclerView.f5472d.g()) {
            z10 = false;
        }
        if (z10 || recyclerView.getLayoutManager() == null) {
            return false;
        }
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f5563b;
        return layoutManager.s0(recyclerView2.f5468b, recyclerView2.f5487p0, i10, bundle);
    }
}
