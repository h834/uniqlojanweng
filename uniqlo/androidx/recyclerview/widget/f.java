package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: DefaultItemAnimator.java */
/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f5689a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f5690b;

    public f(l lVar, ArrayList arrayList) {
        this.f5690b = lVar;
        this.f5689a = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f5689a;
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            l lVar = this.f5690b;
            if (hasNext) {
                RecyclerView.d0 d0Var = (RecyclerView.d0) it.next();
                lVar.getClass();
                View view = d0Var.f5531a;
                ViewPropertyAnimator animate = view.animate();
                lVar.f5726o.add(d0Var);
                animate.alpha(1.0f).setDuration(lVar.f5555c).setListener(new h(view, animate, lVar, d0Var)).start();
            } else {
                arrayList.clear();
                lVar.f5723l.remove(arrayList);
                return;
            }
        }
    }
}
