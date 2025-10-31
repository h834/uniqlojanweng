package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: DefaultItemAnimator.java */
/* loaded from: classes.dex */
public final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f5680a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f5681b;

    public e(l lVar, ArrayList arrayList) {
        this.f5681b = lVar;
        this.f5680a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        ArrayList arrayList = this.f5680a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            l lVar = this.f5681b;
            if (hasNext) {
                l.a aVar = (l.a) it.next();
                lVar.getClass();
                RecyclerView.d0 d0Var = aVar.f5730a;
                View view2 = null;
                if (d0Var == null) {
                    view = null;
                } else {
                    view = d0Var.f5531a;
                }
                RecyclerView.d0 d0Var2 = aVar.f5731b;
                if (d0Var2 != null) {
                    view2 = d0Var2.f5531a;
                }
                ArrayList<RecyclerView.d0> arrayList2 = lVar.f5729r;
                long j10 = lVar.f5558f;
                if (view != null) {
                    ViewPropertyAnimator duration = view.animate().setDuration(j10);
                    arrayList2.add(aVar.f5730a);
                    duration.translationX(aVar.f5734e - aVar.f5732c);
                    duration.translationY(aVar.f5735f - aVar.f5733d);
                    duration.alpha(0.0f).setListener(new j(lVar, aVar, duration, view)).start();
                }
                if (view2 != null) {
                    ViewPropertyAnimator animate = view2.animate();
                    arrayList2.add(aVar.f5731b);
                    animate.translationX(0.0f).translationY(0.0f).setDuration(j10).alpha(1.0f).setListener(new k(lVar, aVar, animate, view2)).start();
                }
            } else {
                arrayList.clear();
                lVar.f5725n.remove(arrayList);
                return;
            }
        }
    }
}
