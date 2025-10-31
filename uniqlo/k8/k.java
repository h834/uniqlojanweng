package k8;

import aj.t;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageLocal.kt */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final File f20642a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final File f20643b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final jh.h f20644c;

    /* compiled from: MessageLocal.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class a extends oh.a<List<? extends String>> {
    }

    public k(@NotNull File messageFile, @NotNull File messageIdFile, @NotNull jh.h gson) {
        Intrinsics.checkNotNullParameter(messageFile, "messageFile");
        Intrinsics.checkNotNullParameter(messageIdFile, "messageIdFile");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.f20642a = messageFile;
        this.f20643b = messageIdFile;
        this.f20644c = gson;
    }

    public final List<String> a() {
        try {
            FileReader fileReader = new FileReader(this.f20643b);
            try {
                jh.h hVar = this.f20644c;
                Type type = new a().getType();
                hVar.getClass();
                List<String> list = (List) hVar.c(fileReader, oh.a.get(type));
                t.F(fileReader, null);
                return list;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    t.F(fileReader, th2);
                    throw th3;
                }
            }
        } catch (JsonIOException | JsonSyntaxException | FileNotFoundException unused) {
            return null;
        }
    }
}
