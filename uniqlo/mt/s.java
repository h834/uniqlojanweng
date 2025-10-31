package mt;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public final class s {
    @NotNull
    public static final w a(@NotNull b0 b0Var) {
        Intrinsics.checkNotNullParameter(b0Var, "<this>");
        return new w(b0Var);
    }

    @NotNull
    public static final x b(@NotNull d0 d0Var) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        return new x(d0Var);
    }

    public static final boolean c(@NotNull AssertionError assertionError) {
        boolean z10;
        Logger logger = t.f23763a;
        Intrinsics.checkNotNullParameter(assertionError, "<this>");
        if (assertionError.getCause() == null) {
            return false;
        }
        String message = assertionError.getMessage();
        if (message != null) {
            z10 = kotlin.text.r.q(message, "getsockname failed", false);
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        return true;
    }

    @NotNull
    public static final d d(@NotNull Socket socket) {
        Logger logger = t.f23763a;
        Intrinsics.checkNotNullParameter(socket, "<this>");
        c0 c0Var = new c0(socket);
        OutputStream outputStream = socket.getOutputStream();
        Intrinsics.checkNotNullExpressionValue(outputStream, "getOutputStream()");
        v sink = new v(outputStream, c0Var);
        Intrinsics.checkNotNullParameter(sink, "sink");
        return new d(c0Var, sink);
    }

    @NotNull
    public static final v e(@NotNull OutputStream outputStream) {
        Logger logger = t.f23763a;
        Intrinsics.checkNotNullParameter(outputStream, "<this>");
        return new v(outputStream, new e0());
    }

    @NotNull
    public static final e f(@NotNull Socket socket) {
        Logger logger = t.f23763a;
        Intrinsics.checkNotNullParameter(socket, "<this>");
        c0 c0Var = new c0(socket);
        InputStream inputStream = socket.getInputStream();
        Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream()");
        r source = new r(inputStream, c0Var);
        Intrinsics.checkNotNullParameter(source, "source");
        return new e(c0Var, source);
    }

    @NotNull
    public static final r g(@NotNull InputStream inputStream) {
        Logger logger = t.f23763a;
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        return new r(inputStream, new e0());
    }
}
