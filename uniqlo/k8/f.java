package k8;

import aj.t;
import com.fastretailing.data.message.entity.Message;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import java.io.FileNotFoundException;
import java.io.FileReader;
import kotlin.jvm.internal.Intrinsics;
import wq.p;

/* compiled from: MessageDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class f<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j<Object> f20620a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f20621b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Integer f20622c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f20623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f20624e;

    public f(j<Object> jVar, String str, Integer num, Integer num2, String str2) {
        this.f20620a = jVar;
        this.f20621b = str;
        this.f20622c = num;
        this.f20623d = num2;
        this.f20624e = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        Message message;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        j<Object> jVar = this.f20620a;
        ir.m mVar = null;
        if (booleanValue) {
            k kVar = jVar.f20635b;
            kVar.getClass();
            try {
                FileReader fileReader = new FileReader(kVar.f20642a);
                try {
                    message = (Message) kVar.f20644c.b(fileReader, Message.class);
                    t.F(fileReader, null);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        t.F(fileReader, th2);
                        throw th3;
                    }
                }
            } catch (JsonIOException | JsonSyntaxException | FileNotFoundException unused) {
            }
            if (message != null) {
                mVar = p.f(message);
            }
            if (mVar != null) {
                ir.h b9 = jVar.f20634a.b(this.f20621b, this.f20624e, this.f20622c, this.f20623d);
                d dVar = new d(jVar);
                b9.getClass();
                ir.h hVar = new ir.h(b9, dVar);
                Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
                return hVar;
            }
            return mVar;
        }
        message = null;
        if (message != null) {
        }
        if (mVar != null) {
        }
    }
}
