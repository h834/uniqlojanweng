package androidx.recyclerview.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;

/* compiled from: SimpleItemAnimator.java */
/* loaded from: classes.dex */
public abstract class c0 extends RecyclerView.k {

    /* renamed from: g, reason: collision with root package name */
    public final boolean f5673g = true;

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public final boolean a(@NonNull RecyclerView.d0 d0Var, @NonNull RecyclerView.d0 d0Var2, @NonNull RecyclerView.k.c cVar, @NonNull RecyclerView.k.c cVar2) {
        int i10;
        int i11;
        int i12 = cVar.f5559a;
        int i13 = cVar.f5560b;
        if (d0Var2.p()) {
            int i14 = cVar.f5559a;
            i11 = cVar.f5560b;
            i10 = i14;
        } else {
            i10 = cVar2.f5559a;
            i11 = cVar2.f5560b;
        }
        l lVar = (l) this;
        if (d0Var == d0Var2) {
            return lVar.g(d0Var, i12, i13, i10, i11);
        }
        View view = d0Var.f5531a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        lVar.l(d0Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        lVar.l(d0Var2);
        float f10 = -((int) ((i10 - i12) - translationX));
        View view2 = d0Var2.f5531a;
        view2.setTranslationX(f10);
        view2.setTranslationY(-((int) ((i11 - i13) - translationY)));
        view2.setAlpha(0.0f);
        lVar.f5722k.add(new l.a(d0Var, d0Var2, i12, i13, i10, i11));
        return true;
    }

    public abstract boolean g(RecyclerView.d0 d0Var, int i10, int i11, int i12, int i13);
}
