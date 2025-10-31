package com.google.android.play.core.integrity;

import com.google.android.play.core.integrity.StandardIntegrityManager;

/* compiled from: com.google.android.play:integrity@@1.3.0 */
/* loaded from: classes2.dex */
final class h extends StandardIntegrityManager.StandardIntegrityTokenRequest {

    /* renamed from: a, reason: collision with root package name */
    private final String f9782a;

    public /* synthetic */ h(String str, g gVar) {
        this.f9782a = str;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityTokenRequest
    public final String a() {
        return this.f9782a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StandardIntegrityManager.StandardIntegrityTokenRequest)) {
            return false;
        }
        StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest = (StandardIntegrityManager.StandardIntegrityTokenRequest) obj;
        String str = this.f9782a;
        if (str == null) {
            if (standardIntegrityTokenRequest.a() == null) {
                return true;
            }
            return false;
        }
        return str.equals(standardIntegrityTokenRequest.a());
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f9782a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode ^ 1000003;
    }

    public final String toString() {
        return a0.a.n(new StringBuilder("StandardIntegrityTokenRequest{requestHash="), this.f9782a, "}");
    }
}
