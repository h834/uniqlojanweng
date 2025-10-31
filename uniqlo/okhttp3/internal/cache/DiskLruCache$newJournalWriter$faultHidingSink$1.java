package okhttp3.internal.cache;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import okhttp3.internal.Util;

/* compiled from: DiskLruCache.kt */
@Metadata
/* loaded from: classes2.dex */
final class DiskLruCache$newJournalWriter$faultHidingSink$1 extends j implements Function1<IOException, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ DiskLruCache f26232a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskLruCache$newJournalWriter$faultHidingSink$1(DiskLruCache diskLruCache) {
        super(1);
        this.f26232a = diskLruCache;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(IOException iOException) {
        IOException it = iOException;
        Intrinsics.checkNotNullParameter(it, "it");
        byte[] bArr = Util.f26162a;
        this.f26232a.u = true;
        return Unit.f21786a;
    }
}
