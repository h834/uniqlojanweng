package bl;

import android.net.Uri;
import android.util.Base64;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import k7.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import mt.k;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoginUrlProviderImpl.kt */
/* loaded from: classes2.dex */
public final class d implements c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6852a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final k7.b f6853b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.b f6854c;

    public d(@NotNull String loginScheme, @NotNull k7.b endpoint, @NotNull w7.b apiParameter) {
        Intrinsics.checkNotNullParameter(loginScheme, "loginScheme");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        this.f6852a = loginScheme;
        this.f6853b = endpoint;
        this.f6854c = apiParameter;
    }

    @Override // bl.c
    @NotNull
    public final Uri a() {
        Uri.Builder builder = new Uri.Builder();
        k7.b bVar = this.f6853b;
        bVar.getClass();
        Uri.Builder authority = builder.scheme("https").authority(bVar.i(false));
        w7.b bVar2 = this.f6854c;
        Uri build = authority.appendEncodedPath(bVar2.B0() + "/" + bVar2.getLocale() + "/account/registry/complete").build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    @Override // bl.c
    @NotNull
    public final Uri b() {
        Uri.Builder builder = new Uri.Builder();
        k7.b bVar = this.f6853b;
        bVar.getClass();
        Uri.Builder authority = builder.scheme("https").authority(bVar.i(false));
        w7.b bVar2 = this.f6854c;
        Uri build = authority.appendPath(bVar2.B0()).appendPath(bVar2.getLocale()).appendPath("account").appendPath("registry").appendQueryParameter("_fr", "android").build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    @Override // bl.c
    @NotNull
    public final Uri c() {
        Uri build = new Uri.Builder().scheme(this.f6852a).authority("login").path("callback").appendQueryParameter("state", "").appendQueryParameter("code", "").build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    @Override // bl.c
    @NotNull
    public final String d(int i10) {
        byte[] bArr = new byte[i10];
        new SecureRandom().nextBytes(bArr);
        byte[] encode = Base64.encode(bArr, 8);
        Intrinsics.c(encode);
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        return n.n(n.n(new String(encode, UTF_8), "\n", ""), "=", "");
    }

    @Override // bl.c
    @NotNull
    public final Uri e(@NotNull String state, @NotNull String codeVerifier) {
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(codeVerifier, "codeVerifier");
        k7.b bVar = this.f6853b;
        b.f fVar = bVar.f20612c;
        b.f fVar2 = b.f.V2;
        w7.b bVar2 = this.f6854c;
        if (fVar == fVar2) {
            k kVar = k.f23745d;
            String n10 = n.n(k.a.c(codeVerifier).h("SHA-256").e(), "=", "");
            String d5 = d(33);
            Uri parse = Uri.parse(bVar.g());
            Uri build = new Uri.Builder().scheme(parse.getScheme()).authority(parse.getAuthority()).appendPath(bVar2.B0()).appendEncodedPath("api/native-app/v5").appendPath(bVar2.getLocale()).appendPath("connect").appendQueryParameter("codeChallenge", n10).appendQueryParameter("nonce", d5).appendQueryParameter("state", state).build();
            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
            return build;
        }
        k kVar2 = k.f23745d;
        String n11 = n.n(k.a.c(codeVerifier).h("SHA-256").e(), "=", "");
        String d10 = d(33);
        Uri parse2 = Uri.parse(bVar.a());
        String encodedPath = parse2.getEncodedPath();
        if (encodedPath != null) {
            str = encodedPath.substring(1);
            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
        } else {
            str = null;
        }
        Uri build2 = new Uri.Builder().scheme(parse2.getScheme()).authority(parse2.getAuthority()).appendEncodedPath(str).appendPath(bVar2.a()).appendPath(bVar2.B0()).appendPath("accounts").appendPath("oauth").appendQueryParameter("codeChallenge", n11).appendQueryParameter("nonce", d10).appendQueryParameter("state", state).appendQueryParameter("locale", bVar2.getLocale()).build();
        Intrinsics.checkNotNullExpressionValue(build2, "build(...)");
        return build2;
    }
}
