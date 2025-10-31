package l2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: AdaptationSet.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f22048a;

    /* renamed from: b, reason: collision with root package name */
    public final int f22049b;

    /* renamed from: c, reason: collision with root package name */
    public final List<j> f22050c;

    /* renamed from: d, reason: collision with root package name */
    public final List<e> f22051d;

    /* renamed from: e, reason: collision with root package name */
    public final List<e> f22052e;

    /* renamed from: f, reason: collision with root package name */
    public final List<e> f22053f;

    public a(int i10, int i11, ArrayList arrayList, List list, List list2, List list3) {
        this.f22048a = i10;
        this.f22049b = i11;
        this.f22050c = Collections.unmodifiableList(arrayList);
        this.f22051d = Collections.unmodifiableList(list);
        this.f22052e = Collections.unmodifiableList(list2);
        this.f22053f = Collections.unmodifiableList(list3);
    }
}
