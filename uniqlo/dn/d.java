package dn;

import androidx.media3.datasource.HttpDataSource;
import androidx.media3.exoplayer.upstream.b;
import com.facebook.stetho.server.http.HttpStatus;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import qs.c;

/* compiled from: CustomVideoPlayerLoadErrorHandlingPolicy.kt */
/* loaded from: classes2.dex */
public final class d extends androidx.media3.exoplayer.upstream.a {
    public d() {
        super(1);
    }

    @Override // androidx.media3.exoplayer.upstream.a, androidx.media3.exoplayer.upstream.b
    public final long a(@NotNull b.c loadErrorInfo) {
        Intrinsics.checkNotNullParameter(loadErrorInfo, "loadErrorInfo");
        if (loadErrorInfo.f5228a instanceof HttpDataSource.HttpDataSourceException) {
            int min = (1 << Math.min(loadErrorInfo.f5229b - 1, 2)) * HttpStatus.HTTP_INTERNAL_SERVER_ERROR;
            IntRange c10 = kotlin.ranges.f.c(0, HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
            c.a random = qs.c.f28882a;
            Intrinsics.checkNotNullParameter(c10, "<this>");
            Intrinsics.checkNotNullParameter(random, "random");
            try {
                return min + qs.d.a(random, c10);
            } catch (IllegalArgumentException e10) {
                throw new NoSuchElementException(e10.getMessage());
            }
        }
        return super.a(loadErrorInfo);
    }
}
