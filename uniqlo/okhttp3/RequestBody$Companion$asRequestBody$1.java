package okhttp3;

import java.io.File;
import java.io.FileInputStream;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mt.e0;
import mt.i;
import mt.r;
import mt.t;
import org.jetbrains.annotations.NotNull;

/* compiled from: RequestBody.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RequestBody$Companion$asRequestBody$1 extends RequestBody {
    @Override // okhttp3.RequestBody
    public final long a() {
        throw null;
    }

    @Override // okhttp3.RequestBody
    public final MediaType b() {
        return null;
    }

    @Override // okhttp3.RequestBody
    public final void d(@NotNull i sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Logger logger = t.f23763a;
        Intrinsics.checkNotNullParameter(null, "<this>");
        r rVar = new r(new FileInputStream((File) null), e0.f23736d);
        try {
            sink.T(rVar);
            aj.t.F(rVar, null);
        } finally {
        }
    }
}
