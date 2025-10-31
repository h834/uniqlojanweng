package lf;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;

/* compiled from: JsonDataEncoderBuilder.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f22412a;

    public d(e eVar) {
        this.f22412a = eVar;
    }

    public final String a(@NonNull Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            b(obj, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public final void b(@NonNull Object obj, @NonNull Writer writer) {
        e eVar = this.f22412a;
        f fVar = new f(writer, eVar.f22416a, eVar.f22417b, eVar.f22418c, eVar.f22419d);
        fVar.h(obj);
        fVar.j();
        fVar.f22422b.flush();
    }
}
