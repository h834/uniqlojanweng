package androidx.work;

import android.net.Uri;
import androidx.annotation.NonNull;
import g5.g;
import g5.v;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import q5.y;

/* loaded from: classes.dex */
public final class WorkerParameters {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final UUID f5969a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final c f5970b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final Executor f5971c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final s5.b f5972d;

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public final v f5973e;

    /* renamed from: f, reason: collision with root package name */
    @NonNull
    public final g f5974f;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public List<String> f5975a = Collections.emptyList();

        /* renamed from: b, reason: collision with root package name */
        @NonNull
        public List<Uri> f5976b = Collections.emptyList();
    }

    public WorkerParameters(@NonNull UUID uuid, @NonNull c cVar, @NonNull List list, @NonNull ExecutorService executorService, @NonNull s5.b bVar, @NonNull v vVar, @NonNull y yVar) {
        this.f5969a = uuid;
        this.f5970b = cVar;
        new HashSet(list);
        this.f5971c = executorService;
        this.f5972d = bVar;
        this.f5973e = vVar;
        this.f5974f = yVar;
    }
}
