package l2;

import android.net.Uri;
import d2.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* compiled from: DashManifest.java */
/* loaded from: classes.dex */
public final class c implements r2.b<c> {

    /* renamed from: a, reason: collision with root package name */
    public final long f22058a;

    /* renamed from: b, reason: collision with root package name */
    public final long f22059b;

    /* renamed from: c, reason: collision with root package name */
    public final long f22060c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f22061d;

    /* renamed from: e, reason: collision with root package name */
    public final long f22062e;

    /* renamed from: f, reason: collision with root package name */
    public final long f22063f;

    /* renamed from: g, reason: collision with root package name */
    public final long f22064g;
    public final long h;

    /* renamed from: i, reason: collision with root package name */
    public final o f22065i;

    /* renamed from: j, reason: collision with root package name */
    public final l f22066j;

    /* renamed from: k, reason: collision with root package name */
    public final Uri f22067k;

    /* renamed from: l, reason: collision with root package name */
    public final h f22068l;

    /* renamed from: m, reason: collision with root package name */
    public final List<g> f22069m;

    public c(long j10, long j11, long j12, boolean z10, long j13, long j14, long j15, long j16, h hVar, o oVar, l lVar, Uri uri, ArrayList arrayList) {
        this.f22058a = j10;
        this.f22059b = j11;
        this.f22060c = j12;
        this.f22061d = z10;
        this.f22062e = j13;
        this.f22063f = j14;
        this.f22064g = j15;
        this.h = j16;
        this.f22068l = hVar;
        this.f22065i = oVar;
        this.f22067k = uri;
        this.f22066j = lVar;
        this.f22069m = arrayList;
    }

    @Override // r2.b
    public final c a(List list) {
        long j10;
        c cVar = this;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new a2.o());
        ArrayList arrayList = new ArrayList();
        long j11 = 0;
        int i10 = 0;
        while (i10 < c()) {
            if (((a2.o) linkedList.peek()).f165a != i10) {
                long d5 = cVar.d(i10);
                if (d5 != -9223372036854775807L) {
                    j11 += d5;
                }
            } else {
                g b9 = cVar.b(i10);
                List<a> list2 = b9.f22092c;
                a2.o oVar = (a2.o) linkedList.poll();
                int i11 = oVar.f165a;
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    int i12 = oVar.f166b;
                    a aVar = list2.get(i12);
                    List<j> list3 = aVar.f22050c;
                    ArrayList arrayList3 = new ArrayList();
                    do {
                        arrayList3.add(list3.get(oVar.f167c));
                        oVar = (a2.o) linkedList.poll();
                        if (oVar.f165a != i11) {
                            break;
                        }
                    } while (oVar.f166b == i12);
                    List<a> list4 = list2;
                    arrayList2.add(new a(aVar.f22048a, aVar.f22049b, arrayList3, aVar.f22051d, aVar.f22052e, aVar.f22053f));
                    if (oVar.f165a != i11) {
                        break;
                    }
                    list2 = list4;
                }
                linkedList.addFirst(oVar);
                arrayList.add(new g(b9.f22090a, b9.f22091b - j11, arrayList2, b9.f22093d));
            }
            i10++;
            cVar = this;
        }
        long j12 = cVar.f22059b;
        if (j12 != -9223372036854775807L) {
            j10 = j12 - j11;
        } else {
            j10 = -9223372036854775807L;
        }
        return new c(cVar.f22058a, j10, cVar.f22060c, cVar.f22061d, cVar.f22062e, cVar.f22063f, cVar.f22064g, cVar.h, cVar.f22068l, cVar.f22065i, cVar.f22066j, cVar.f22067k, arrayList);
    }

    public final g b(int i10) {
        return this.f22069m.get(i10);
    }

    public final int c() {
        return this.f22069m.size();
    }

    public final long d(int i10) {
        long j10;
        long j11;
        List<g> list = this.f22069m;
        if (i10 == list.size() - 1) {
            j10 = this.f22059b;
            if (j10 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j11 = list.get(i10).f22091b;
        } else {
            j10 = list.get(i10 + 1).f22091b;
            j11 = list.get(i10).f22091b;
        }
        return j10 - j11;
    }

    public final long e(int i10) {
        return y.K(d(i10));
    }
}
