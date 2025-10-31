package u5;

import android.graphics.Rect;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: LottieComposition.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public Map<String, List<c6.e>> f32052c;

    /* renamed from: d, reason: collision with root package name */
    public Map<String, k> f32053d;

    /* renamed from: e, reason: collision with root package name */
    public Map<String, z5.c> f32054e;

    /* renamed from: f, reason: collision with root package name */
    public List<z5.h> f32055f;

    /* renamed from: g, reason: collision with root package name */
    public w.i<z5.d> f32056g;
    public w.e<c6.e> h;

    /* renamed from: i, reason: collision with root package name */
    public List<c6.e> f32057i;

    /* renamed from: j, reason: collision with root package name */
    public Rect f32058j;

    /* renamed from: k, reason: collision with root package name */
    public float f32059k;

    /* renamed from: l, reason: collision with root package name */
    public float f32060l;

    /* renamed from: m, reason: collision with root package name */
    public float f32061m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f32062n;

    /* renamed from: a, reason: collision with root package name */
    public final r f32050a = new r();

    /* renamed from: b, reason: collision with root package name */
    public final HashSet<String> f32051b = new HashSet<>();

    /* renamed from: o, reason: collision with root package name */
    public int f32063o = 0;

    public final void a(String str) {
        g6.c.b(str);
        this.f32051b.add(str);
    }

    public final float b() {
        return ((this.f32060l - this.f32059k) / this.f32061m) * 1000.0f;
    }

    public final z5.h c(String str) {
        this.f32055f.size();
        for (int i10 = 0; i10 < this.f32055f.size(); i10++) {
            z5.h hVar = this.f32055f.get(i10);
            String str2 = hVar.f38070a;
            boolean z10 = true;
            if (!str2.equalsIgnoreCase(str) && (!str2.endsWith("\r") || !str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                z10 = false;
            }
            if (z10) {
                return hVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator<c6.e> it = this.f32057i.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().a("\t"));
        }
        return sb2.toString();
    }
}
