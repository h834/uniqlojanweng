package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: DefaultItemAnimator.java */
/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f5674a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f5675b;

    public d(l lVar, ArrayList arrayList) {
        this.f5675b = lVar;
        this.f5674a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f5674a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            l lVar = this.f5675b;
            if (hasNext) {
                l.b bVar = (l.b) it.next();
                RecyclerView.d0 d0Var = bVar.f5736a;
                lVar.getClass();
                View view = d0Var.f5531a;
                int i10 = bVar.f5739d - bVar.f5737b;
                int i11 = bVar.f5740e - bVar.f5738c;
                if (i10 != 0) {
                    view.animate().translationX(0.0f);
                }
                if (i11 != 0) {
                    view.animate().translationY(0.0f);
                }
                ViewPropertyAnimator animate = view.animate();
                lVar.f5727p.add(d0Var);
                animate.setDuration(lVar.f5557e).setListener(new i(lVar, d0Var, i10, view, i11, animate)).start();
            } else {
                arrayList.clear();
                lVar.f5724m.remove(arrayList);
                return;
            }
        }
    }
}
