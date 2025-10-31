package t2;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: LoadEventInfo.java */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicLong f31419b = new AtomicLong();

    /* renamed from: a, reason: collision with root package name */
    public final Map<String, List<String>> f31420a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(long j10, e2.d dVar, long j11) {
        this(Collections.emptyMap());
        Uri uri = dVar.f12412a;
    }

    public j(Map map) {
        this.f31420a = map;
    }
}
