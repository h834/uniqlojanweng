package h5;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkDatabasePathHelper.kt */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final String f15475a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final String[] f15476b;

    static {
        String f10 = g5.l.f("WrkDbPathHelper");
        Intrinsics.checkNotNullExpressionValue(f10, "tagWithPrefix(\"WrkDbPathHelper\")");
        f15475a = f10;
        f15476b = new String[]{"-journal", "-shm", "-wal"};
    }
}
