package okhttp3.internal.cache;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mt.b0;
import mt.g;
import mt.m;
import org.jetbrains.annotations.NotNull;

/* compiled from: FaultHidingSink.kt */
@Metadata
/* loaded from: classes2.dex */
public class FaultHidingSink extends m {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function1<IOException, Unit> f26234b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f26235c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FaultHidingSink(@NotNull b0 delegate, @NotNull Function1<? super IOException, Unit> onException) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(onException, "onException");
        this.f26234b = onException;
    }

    @Override // mt.m, mt.b0
    public final void A(@NotNull g source, long j10) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.f26235c) {
            source.skip(j10);
            return;
        }
        try {
            super.A(source, j10);
        } catch (IOException e10) {
            this.f26235c = true;
            this.f26234b.invoke(e10);
        }
    }

    @Override // mt.m, mt.b0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f26235c) {
            return;
        }
        try {
            super.close();
        } catch (IOException e10) {
            this.f26235c = true;
            this.f26234b.invoke(e10);
        }
    }

    @Override // mt.m, mt.b0, java.io.Flushable
    public final void flush() {
        if (this.f26235c) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e10) {
            this.f26235c = true;
            this.f26234b.invoke(e10);
        }
    }
}
