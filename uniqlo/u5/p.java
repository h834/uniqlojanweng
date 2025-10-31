package u5;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: LottieTask.java */
/* loaded from: classes.dex */
public final class p implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f32154a;

    public p(q qVar) {
        this.f32154a = qVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.f32154a.f32159d == null) {
            return;
        }
        o<T> oVar = this.f32154a.f32159d;
        V v4 = oVar.f32152a;
        if (v4 != 0) {
            q qVar = this.f32154a;
            synchronized (qVar) {
                Iterator it = new ArrayList(qVar.f32156a).iterator();
                while (it.hasNext()) {
                    ((l) it.next()).onResult(v4);
                }
            }
            return;
        }
        q qVar2 = this.f32154a;
        Throwable th2 = oVar.f32153b;
        synchronized (qVar2) {
            ArrayList arrayList = new ArrayList(qVar2.f32157b);
            if (arrayList.isEmpty()) {
                g6.c.f14630a.getClass();
                HashSet hashSet = g6.b.f14629a;
                if (!hashSet.contains("Lottie encountered an error but no failure listener was added:")) {
                    Log.w("LOTTIE", "Lottie encountered an error but no failure listener was added:", th2);
                    hashSet.add("Lottie encountered an error but no failure listener was added:");
                }
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((l) it2.next()).onResult(th2);
            }
        }
    }
}
