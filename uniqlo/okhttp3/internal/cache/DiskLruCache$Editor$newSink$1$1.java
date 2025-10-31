package okhttp3.internal.cache;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import okhttp3.internal.cache.DiskLruCache;

/* compiled from: DiskLruCache.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DiskLruCache$Editor$newSink$1$1 extends j implements Function1<IOException, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DiskLruCache f26212a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DiskLruCache.Editor f26213b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskLruCache$Editor$newSink$1$1(DiskLruCache diskLruCache, DiskLruCache.Editor editor) {
        super(1);
        this.f26212a = diskLruCache;
        this.f26213b = editor;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(IOException iOException) {
        IOException it = iOException;
        Intrinsics.checkNotNullParameter(it, "it");
        DiskLruCache diskLruCache = this.f26212a;
        DiskLruCache.Editor editor = this.f26213b;
        synchronized (diskLruCache) {
            editor.c();
        }
        return Unit.f21786a;
    }
}
