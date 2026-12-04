package org.fenixedu.academic.domain.studentCurriculum;

import org.fenixedu.academic.domain.Enrolment;
import org.fenixedu.academic.domain.IEnrolment;
import org.fenixedu.academic.domain.exceptions.DomainException;

public abstract class CreditsSource extends CreditsSource_Base {

    protected CreditsSource() {
        super();
    }

    static public CreditsSource create(final Credits credits, final IEnrolment enrolment) {
        if (enrolment.isExternalEnrolment()) {
            return new ExternalEnrolmentWrapper(credits, (ExternalEnrolment) enrolment);

        } else if (enrolment.isEnrolment()) {
            return new InternalEnrolmentWrapper(credits, (Enrolment) enrolment);

        } else {
            throw new DomainException("error.EnrolmentWrapper.unknown.enrolment");
        }
    }

}