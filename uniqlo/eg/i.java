package eg;

import com.google.firebase.inappmessaging.model.MessageType;
import java.util.Map;

/* compiled from: InAppMessage.java */
/* loaded from: classes2.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public final MessageType f12937a;

    /* renamed from: b, reason: collision with root package name */
    public final e f12938b;

    /* renamed from: c, reason: collision with root package name */
    public final Map<String, String> f12939c;

    public i(e eVar, MessageType messageType, Map<String, String> map) {
        this.f12938b = eVar;
        this.f12937a = messageType;
        this.f12939c = map;
    }

    @Deprecated
    public g a() {
        return null;
    }
}
