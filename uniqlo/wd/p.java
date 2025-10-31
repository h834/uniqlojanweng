package wd;

import com.google.android.gms.common.api.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wd.c;

/* compiled from: Splitter.java */
/* loaded from: classes2.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final c f34189a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f34190b;

    /* renamed from: c, reason: collision with root package name */
    public final b f34191c;

    /* renamed from: d, reason: collision with root package name */
    public final int f34192d;

    /* compiled from: Splitter.java */
    /* loaded from: classes2.dex */
    public static abstract class a extends wd.b<String> {

        /* renamed from: c, reason: collision with root package name */
        public final CharSequence f34193c;

        /* renamed from: d, reason: collision with root package name */
        public final c f34194d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f34195e;

        /* renamed from: f, reason: collision with root package name */
        public int f34196f = 0;

        /* renamed from: i, reason: collision with root package name */
        public int f34197i;

        public a(p pVar, CharSequence charSequence) {
            this.f34194d = pVar.f34189a;
            this.f34195e = pVar.f34190b;
            this.f34197i = pVar.f34192d;
            this.f34193c = charSequence;
        }
    }

    /* compiled from: Splitter.java */
    /* loaded from: classes2.dex */
    public interface b {
    }

    public p(b bVar, boolean z10, c.AbstractC0498c abstractC0498c, int i10) {
        this.f34191c = bVar;
        this.f34190b = z10;
        this.f34189a = abstractC0498c;
        this.f34192d = i10;
    }

    public static p a(char c10) {
        return new p(new o(new c.b(c10)), false, c.d.f34165b, a.e.API_PRIORITY_OTHER);
    }

    public final List<String> b(CharSequence charSequence) {
        charSequence.getClass();
        o oVar = (o) this.f34191c;
        oVar.getClass();
        n nVar = new n(oVar, this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (nVar.hasNext()) {
            arrayList.add(nVar.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
