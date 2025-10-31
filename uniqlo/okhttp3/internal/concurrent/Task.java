package okhttp3.internal.concurrent;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Task.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class Task {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f26236a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f26237b;

    /* renamed from: c, reason: collision with root package name */
    public TaskQueue f26238c;

    /* renamed from: d, reason: collision with root package name */
    public long f26239d;

    public Task(@NotNull String name, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f26236a = name;
        this.f26237b = z10;
        this.f26239d = -1L;
    }

    public abstract long a();

    @NotNull
    public final String toString() {
        return this.f26236a;
    }
}
