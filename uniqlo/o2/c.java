package o2;

import java.util.Collections;
import java.util.List;

/* compiled from: HlsPlaylist.java */
/* loaded from: classes.dex */
public abstract class c implements r2.b<c> {

    /* renamed from: a, reason: collision with root package name */
    public final String f25543a;

    /* renamed from: b, reason: collision with root package name */
    public final List<String> f25544b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f25545c;

    public c(String str, List<String> list, boolean z10) {
        this.f25543a = str;
        this.f25544b = Collections.unmodifiableList(list);
        this.f25545c = z10;
    }
}
